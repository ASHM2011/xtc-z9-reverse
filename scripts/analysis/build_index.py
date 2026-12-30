#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Dump metadata for carved APKs and build INDEX.md for analysis/rev/full."""
import os, re, glob, json, zipfile, subprocess, time

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
SYS = os.path.join(ROOT, "analysis/rev/sys")
CARVED = os.path.join(ROOT, "analysis/carved_ud")
DEV = os.path.join(FULL, "device_apks")
UNPACKED = os.path.join(FULL, "unpacked")
AAPT = "/home/ashm/Android/Sdk/build-tools/36.0.0/aapt2"

def parse_badging(path):
    pkg = ver = label = ""
    if os.path.exists(path):
        t = open(path, errors="replace").read()
        m = re.search(r"^package: name='([^']*)'.*?versionName='([^']*)'", t, re.M)
        if m:
            pkg, ver = m.group(1), m.group(2)
        m2 = re.search(r"^application-label:'([^']*)'", t, re.M)
        if m2:
            label = m2.group(1)
    return pkg, ver, label

def parse_manifest_counts(path):
    if not os.path.exists(path):
        return 0, 0, 0, []
    TAGS = ('activity', 'activity-alias', 'service', 'receiver', 'provider')
    lines = open(path, errors="replace").read().splitlines()
    comps = []
    cur = None
    for raw in lines:
        s = raw.strip()
        if s.startswith('E: '):
            mm = re.match(r'E: ([\w-]+)', s)
            tag = mm.group(1) if mm else ''
            if cur is not None and tag == 'intent-filter':
                cur['if'] = True
            elif tag in TAGS:
                if cur:
                    comps.append(cur)
                cur = {'tag': tag, 'attrs': {}, 'if': False}
            elif tag == 'application':
                pass
            else:
                if cur:
                    comps.append(cur)
                cur = None
        elif s.startswith('A: ') and cur is not None:
            a = re.match(r'A: .*:([A-Za-z0-9_-]+)\(0x[0-9a-f]+\)=(.*)$', s)
            if a:
                cur['attrs'].setdefault(a.group(1), a.group(2).strip())
    if cur:
        comps.append(cur)
    exp = 0
    noperm = []
    for c in comps:
        at = c['attrs']
        ex = at.get('exported', '')
        isexp = True if ex == 'true' else (False if ex == 'false' else c['if'])
        if not isexp:
            continue
        exp += 1
        hasp = any(k in at for k in ('permission', 'readPermission', 'writePermission'))
        if not hasp:
            nm = at.get('name', '').strip('"').split('/')[-1].strip('"')
            noperm.append(nm)
    return len(comps), exp, len(noperm), noperm

KEY = {'INSTALL_PACKAGES': '装包', 'DELETE_PACKAGES': '卸包', 'REBOOT': '重启', 'CLEAR_APP_USER_DATA': '清数据',
       'WRITE_SECURE_SETTINGS': '写安全设置', 'RECORD_AUDIO': '录音', 'CAMERA': '相机', 'SYSTEM_CAMERA': '系统相机',
       'READ_SMS': '读短信', 'RECEIVE_SMS': '收短信', 'SEND_SMS': '发短信', 'ACCESS_FINE_LOCATION': '定位',
       'ACCESS_COARSE_LOCATION': '粗定位', 'READ_CONTACTS': '通讯录', 'WRITE_CONTACTS': '改通讯录', 'CALL_PHONE': '拨号',
       'PROCESS_OUTGOING_CALLS': '监听拨号', 'READ_PHONE_STATE': '机主信息', 'CALL_PRIVILEGED': '特权拨号',
       'SET_TIME': '改时间', 'GET_ACCOUNTS': '账户', 'MOUNT_UNMOUNT_FILESYSTEMS': '挂载', 'FORCE_STOP_PACKAGES': '强停',
       'KILL_BACKGROUND_PROCESSES': '杀后台', 'PACKAGE_USAGE_STATS': 'Usage', 'BIND_DEVICE_ADMIN': '设备管理',
       'SYSTEM_ALERT_WINDOW': '悬浮窗', 'NFC': 'NFC', 'SMARTCARD': '智能卡', 'BLUETOOTH_PRIVILEGED': '蓝牙特权',
       'BODY_SENSORS': '体征', 'QUERY_ALL_PACKAGES': '全包可见', 'CHANGE_CONFIGURATION': '改配置', 'MANAGE_USERS': '用户管理',
       'SET_ACTIVITY_WATCHER': '活动监视', 'WRITE_SETTINGS': '写设置', 'MODIFY_PHONE_STATE': '改电话状态',
       'READ_EXTERNAL_STORAGE': '读存储', 'WRITE_EXTERNAL_STORAGE': '写存储', 'WRITE_MEDIA_STORAGE': '写媒体',
       'READ_CONTENT': '广域读', 'WRITE_CONTENT': '广域写', 'GET_TASKS': '任务', 'REAL_GET_TASKS': '真实任务',
       'MODIFY_AUDIO_SETTINGS': '音频配置', 'CAPTURE_AUDIO_OUTPUT': '录内音', 'CHANGE_WIFI_STATE': '改WiFi',
       'OVERRIDE_WIFI_CONFIG': '改WiFi配置', 'INIT_DATA': '初始化数据', 'INTERACT_ACROSS_USERS': '跨用户', 'SHUTDOWN': '关机',
       'READ_LOGS': '读日志', 'DUMP': 'dump', 'READ_NETWORK_USAGE_HISTORY': '流量史', 'CONNECTIVITY_INTERNAL': '连接内部',
       'RECEIVE_BOOT_COMPLETED': '开机', 'READ_CALL_LOG': '通话记录', 'WRITE_CALL_LOG': '写通话记录', 'READ_DNS': 'DNS读'}

def parse_sensitive(perms_path):
    hits = []
    if not os.path.exists(perms_path):
        return ''
    for l in open(perms_path, errors="replace"):
        m = re.search(r"uses-permission: name='([^']+)'", l)
        if not m:
            continue
        short = m.group(1).split('.')[-1]
        if short in KEY and KEY[short] not in hits:
            hits.append(KEY[short])
    return ",".join(hits)

def count_java(src):
    if not os.path.isdir(src):
        return 0
    done = os.path.join(os.path.dirname(src), '.done')
    if os.path.exists(done):
        t = open(done, errors='replace').read().strip()
        if t.isdigit():
            return int(t)
    return sum(1 for _ in glob.iglob(os.path.join(src, '**', '*.java'), recursive=True))

XTC_DATA_DESC = {
 'com.xtc.i3launcher': '手表桌面（6 dex，最复杂）', 'com.xtc.weichat': '微聊（IM/语音/视频）', 'com.xtc.setting': '手表设置',
 'com.xtc.theme': '个性主题', 'com.xtc.weather': '天气', 'com.xtc.datacenter': '数据中心（位置/体征/设备数据）',
 'com.xtc.equitycard': '权益卡', 'com.xtc.navi.ordinary': '导航（普通版）', 'com.xtc.calculator': '计算器',
 'com.xtc.workplan': '计划/课程表', 'com.xtc.stopclock': '秒表', 'com.xtc.soundrecorder': '录音机',
 'com.xtc.timemanager': '时间大师', 'com.xtc.growthrecord': '成长记录', 'com.android.systemui': 'XTC SystemUI',
}
def xtc_desc(pkg):
    if pkg in XTC_DATA_DESC:
        return XTC_DATA_DESC[pkg]
    if re.search(r'battery|date_|week_|time_|timer_', pkg):
        return '表盘（watchface）'
    return ''

THIRD_DESC = {
 'com.eg.android.AlipayGphone': '支付宝手表版；带 SecurityGuard(libsgmain)+mainplugin；有 root 检测字符串',
 'com.tencent.wxpay.watch': '微信支付手表版；Tinker 热修，无壳',
 'com.netease.xtc.cloudmusic': '网易云音乐手表版；网易易盾加固 7.6.0_757（唯一商业壳）',
 'com.wys.appmarket': '微思应用市场', 'com.qx.wysappmarket': '微思应用市场 CE 版',
 'com.appshare.android.ilisten.watch': '口袋故事/听书', 'com.baidu.bikenavi': '百度导航（APK 无 classes.dex）',
 'com.haoduyoudu.DailyAccounts': '每日手帐/记账', 'com.qinlin.edoor': '亲邻开门', 'com.sawa.tidenext': '潮汐（专注/冥想）',
 'com.tencent.upsport': '鹅伴运动', 'com.wcp.next': 'WCP-Next（未知手表应用）',
 'com.alibaba.wireless.security.mainplugin': '支付宝安全插件（SecurityGuard）',
}
TOOLS = {'com.coderstory.toolkit': 'CorePatch（绕过签名校验）', 'com.solohsu.android.edxp.manager': 'EdXposed Manager',
         'com.zcg.appmanager': 'ZCG 应用管理', 'com.zcg.xtcpatch': 'ZCG 小天才补丁', 'moye.installer.sine': 'moye 安装器',
         'rj.huanli233.lingmarket': '灵市场（第三方市场）', 'ru.bluecat.android.xposed.mods.appsettings': 'Xposed App Settings',
         'com.topjohnwu.magisk': 'Magisk Manager', 'com.huanli233.systemplus': 'SystemPlus（玩机增强）'}

def prepare_apk_meta():
    # map (pkg,ver)->apk from pkgs.txt
    entries = []
    seen_pkg = {}
    rows = []
    for l in open(os.path.join(CARVED, 'pkgs.txt')):
        p = [x.strip() for x in l.strip().split('|')]
        if len(p) < 3 or not p[0].endswith('.apk'):
            continue
        rows.append(p)
        seen_pkg.setdefault(p[1], []).append(p[0])
    done = set()
    for fn, pkg, ver in rows:
        if (pkg, ver) in done:
            continue
        done.add((pkg, ver))
        dname = pkg if len(seen_pkg[pkg]) == 1 else pkg + '__' + ver
        dname = re.sub(r'[^A-Za-z0-9_.@-]', '_', dname)
        base = os.path.join(FULL, 'apps', dname)
        if not os.path.isdir(base):
            continue
        apk = os.path.join(CARVED, fn)
        bf = os.path.join(base, 'badging.txt')
        mf = os.path.join(base, 'manifest.txt')
        pf = os.path.join(base, 'permissions.txt')
        if not os.path.exists(bf):
            with open(bf, 'wb') as w:
                subprocess.run([AAPT, 'dump', 'badging', apk], stdout=w, stderr=subprocess.DEVNULL)
        if not os.path.exists(mf):
            with open(mf, 'wb') as w:
                subprocess.run([AAPT, 'dump', 'xmltree', apk, '--file', 'AndroidManifest.xml'], stdout=w, stderr=subprocess.DEVNULL)
        if not os.path.exists(pf):
            with open(pf, 'wb') as w:
                subprocess.run([AAPT, 'dump', 'permissions', apk], stdout=w, stderr=subprocess.DEVNULL)
        entries.append((dname, pkg, ver, apk))
    # 2026-12-29 adb 补拉的 device_apks（apps/<pkg> 目录为 plain pkg）
    have = {e[0] for e in entries}
    for dname in sorted(os.listdir(os.path.join(FULL, 'apps'))):
        if dname in have:
            continue
        base = os.path.join(FULL, 'apps', dname)
        if not os.path.isdir(base):
            continue
        apk_dir = os.path.join(DEV, dname)
        apk = os.path.join(apk_dir, 'base.apk')
        if not os.path.exists(apk):
            cand = sorted(glob.glob(os.path.join(apk_dir, '*.apk')))
            if not cand:
                continue
            apk = cand[0]
        bf = os.path.join(base, 'badging.txt')
        mf = os.path.join(base, 'manifest.txt')
        pf = os.path.join(base, 'permissions.txt')
        if not os.path.exists(bf):
            with open(bf, 'wb') as w:
                subprocess.run([AAPT, 'dump', 'badging', apk], stdout=w, stderr=subprocess.DEVNULL)
        if not os.path.exists(mf):
            with open(mf, 'wb') as w:
                subprocess.run([AAPT, 'dump', 'xmltree', '--file', 'AndroidManifest.xml', apk], stdout=w, stderr=subprocess.DEVNULL)
        if not os.path.exists(pf):
            with open(pf, 'wb') as w:
                subprocess.run([AAPT, 'dump', 'permissions', apk], stdout=w, stderr=subprocess.DEVNULL)
        pkg, ver, _label = parse_badging(bf)
        entries.append((dname, pkg or dname, ver, apk))
    json.dump(entries, open(os.path.join(FULL, 'apps_meta.json'), 'w'), ensure_ascii=False)

def main():
    prepare_apk_meta()
    entries = json.load(open(os.path.join(FULL, 'apps_meta.json')))
    # sys rows
    sys_rows = []
    for d in sorted(os.listdir(SYS)):
        p = os.path.join(SYS, d)
        if not os.path.isdir(p):
            continue
        pkg, ver, label = parse_badging(os.path.join(p, 'badging.txt'))
        if d == 'XtcInCallUI':
            label = label or 'Phone'
        nc, ne, nn, _ = parse_manifest_counts(os.path.join(p, 'manifest.txt'))
        perms = sum(1 for l in open(os.path.join(p, 'permissions.txt'), errors='replace') if l.strip().startswith('uses-permission')) if os.path.exists(os.path.join(p, 'permissions.txt')) else 0
        sens = parse_sensitive(os.path.join(p, 'permissions.txt'))
        src = os.path.join(FULL, 'sys', d, 'sources')
        dexs = glob.glob(os.path.join(p, 'dex', '*.dex'))
        dexmb = sum(os.path.getsize(x) for x in dexs) / 1e6
        sys_rows.append(dict(name=d, pkg=pkg, ver=ver, label=label, perms=perms, ncomp=f"{nc}/{ne}/{nn}",
                             sens=sens, java=count_java(src), dexmb=dexmb, ndex=len(dexs),
                             path=f"sys/{d}/sources"))
    # xtcservice row
    xws_base = os.path.join(FULL, 'sys', 'XTCService')
    if os.path.isdir(xws_base):
        sys_rows.append(dict(name='XTCService', pkg='com.xtc.xws', ver='11.3.17.Develop_J282', label='XTCService',
                             perms=26, ncomp='11服务/17接收器/9提供器', sens='见 §2.1.1', java=count_java(os.path.join(xws_base, 'sources')),
                             dexmb=12.5, ndex=2, path='sys/XTCService/sources'))
    # app rows
    xtc_apps, third_apps, tools, nodex = [], [], [], []
    for dname, pkg, ver, apk in entries:
        base = os.path.join(FULL, 'apps', dname)
        pkg2, ver2, label = parse_badging(os.path.join(base, 'badging.txt'))
        nc, ne, nn, _ = parse_manifest_counts(os.path.join(base, 'manifest.txt'))
        perms = sum(1 for l in open(os.path.join(base, 'permissions.txt'), errors='replace') if l.strip().startswith('uses-permission')) if os.path.exists(os.path.join(base, 'permissions.txt')) else 0
        sens = parse_sensitive(os.path.join(base, 'permissions.txt'))
        src = os.path.join(base, 'sources')
        java = count_java(src)
        try:
            z = zipfile.ZipFile(apk)
            dx = [n for n in z.namelist() if re.match(r'classes\d*\.dex$', n)]
            dexmb = sum(z.getinfo(n).file_size for n in dx) / 1e6
            ndex = len(dx)
            nso = sum(1 for n in z.namelist() if (n.startswith('lib/') or n.startswith('assets/')) and n.endswith('.so'))
        except Exception:
            dexmb = ndex = nso = 0
        # runtime-unpacked dexes override stub dex stats
        PACKER = {
            'cn.dictcn.android.digitize.oxford_learnerdict_17204': '360加固VIP',
            'cn.dictcn.android.digitize.oxford_necdict_17001': '360加固VIP',
            'com.changba.watch': '360加固VIP',
            'com.leoman.poem': '360加固VIP',
            'com.mygolbs.mybuswatch': '360加固VIP',
            'com.yuedong.sport': '腾讯乐固',
            'cn.dictcn.android.digitize.sw_gjcydcd_10011': '漫犀加固',
            'cn.dictcn.android.digitize.swg_xdhycd_21004': '漫犀加固',
            'cn.dictcn.android.digitize.swg_xhzd_21003': '漫犀加固',
        }
        up = sorted(glob.glob(os.path.join(UNPACKED, dname + '__*.dex')))
        if up:
            dexmb = sum(os.path.getsize(x) for x in up) / 1e6
            ndex = len(up)
            unpacked_note = '；运行时脱壳（' + PACKER.get(dname, '加固壳') + '）'
        else:
            unpacked_note = ''
        row = dict(name=dname, pkg=pkg2 or pkg, ver=ver2 or ver, label=label, perms=perms, ncomp=f"{nc}/{ne}/{nn}",
                   sens=sens, java=java, dexmb=dexmb, ndex=ndex, nso=nso, path=f"apps/{dname}/sources")
        if pkg.startswith('com.xtc.') or pkg == 'com.android.systemui':
            row['desc'] = xtc_desc(pkg) or label
            xtc_apps.append(row)
        elif pkg in TOOLS:
            row['desc'] = TOOLS[pkg] + unpacked_note
            tools.append(row)
        elif ndex == 0:
            row['desc'] = THIRD_DESC.get(pkg, label)
            nodex.append(row)
        else:
            row['desc'] = (THIRD_DESC.get(pkg, label) or '') + unpacked_note
            third_apps.append(row)

    L = []
    def w(s=''):
        L.append(s)
    w("# 全量反编译索引（代码级还原）")
    w()
    w(f"> 生成时间：{time.strftime('%F %T')} ｜ 根目录：`/home/ashm/xtc-z9-dump-20261227/analysis/rev/full/`")
    w()
    w("## 目录与用法")
    w()
    w("- `sys/<App>/sources/`：XTC 系统应用（题大 APK 内没有 classes.dex，代码来自 `/system` 的 oat/vdex，经 carve dex + 修复 adler32/sha1 后用 jadx 反编译）。")
    w("- `apps/<包名>__<版本>/sources/`：从 `userdata.partial.img` 恢复的 46 个完整 APK + 2026-12-29 通过 adb 从设备 `/data/app` 补拉的 78 个缺失 APK（XTC 数据区 App、表盘、第三方表端 App、支付宝安全插件、玩机工具），逐 classesN.dex 分次反编译到同一 sources 目录。")
    w("- `device_apks/<pkg>/`：本次 adb 直接拉取的原始 APK（78 包，1.1GB，md5 与设备一致，未写设备）。`unpacked/`：360加固VIP / Tencent乐固 / 漫犀加固 9 个加固 App 运行时脱壳得到的原始 dex（18 个 dex，98,034 类）。")
    w("- `logs/`：每个应用的 jadx 日志；`decompile_status.tsv`/`device_decompile_status.tsv`：耗时/退出码/java 数；`run_all_jadx.py`、`run_device_jadx.py`、`run_unpacked_jadx.py`：批量脚本（可断点续跑）。")
    w("- 注：`sys/` 下 dex 来自 quickened vdex，jadx 会有部分 decode error 但类/方法/字符串基本完整；表盘等极小应用也一并反编译。")
    w()
    tot_java = sum(r['java'] for r in sys_rows) + sum(r['java'] for r in xtc_apps + third_apps + tools + nodex)
    w(f"**总 java 文件数：{tot_java}**（sys {sum(r['java'] for r in sys_rows)} ｜ apps {sum(r['java'] for r in xtc_apps + third_apps + tools + nodex)}）")
    w()
    w("## 1. XTC 系统级应用（36）")
    w()
    w("| 名称 | 包名 | 版本 | java 数 | 权限 | 组件(总/导/无权限) | 敏感权限 | 源码 |")
    w("|---|---|---|---|---|---|---|---|")
    for r in sys_rows:
        w(f"| {r['name']} {('- '+r['label']) if r['label'] and r['label']!=r['name'] else ''} | `{r['pkg']}` | {r['ver']} | {r['java']} | {r['perms']} | {r['ncomp']} | {r['sens']} | `{r['path']}` |")
    w()
    w("## 2. XTC 数据区 App 与表盘（来自恢复/补拉的 APK）")
    w()
    w("| 目录 | 包名 | 版本 | java 数 | dex数/MB | SO | 权限 | 组件(总/导/无权限) | 敏感权限 | 说明 |")
    w("|---|---|---|---|---|---|---|---|---|---|")
    for r in sorted(xtc_apps, key=lambda x: -x['dexmb']):
        w(f"| {r['name']} | `{r['pkg']}` | {r['ver']} | {r['java']} | {r['ndex']}/{r['dexmb']:.1f} | {r['nso']} | {r['perms']} | {r['ncomp']} | {r['sens']} | {r['desc']} |")
    w()
    w("## 3. 第三方表端应用与插件")
    w()
    w("| 目录 | 包名 | 版本 | java 数 | dex数/MB | SO | 权限 | 组件(总/导/无权限) | 敏感权限 | 说明 |")
    w("|---|---|---|---|---|---|---|---|---|---|")
    for r in sorted(third_apps, key=lambda x: -x['dexmb']):
        w(f"| {r['name']} | `{r['pkg']}` | {r['ver']} | {r['java']} | {r['ndex']}/{r['dexmb']:.1f} | {r['nso']} | {r['perms']} | {r['ncomp']} | {r['sens']} | {r['desc']} |")
    w()
    w("## 4. 玩机工具")
    w()
    w("| 目录 | 包名 | 版本 | java 数 | dex数/MB | 说明 |")
    w("|---|---|---|---|---|---|")
    for r in tools:
        w(f"| {r['name']} | `{r['pkg']}` | {r['ver']} | {r['java']} | {r['ndex']}/{r['dexmb']:.1f} | {r['desc']} |")
    w()
    w("## 5. 无 dex 的 APK（未能反编译）")
    w()
    for r in nodex:
        w(f"- `{r['name']}`：{r['desc']}（APK 内无 classes*.dex）")
    w()
    w("## 6. jadx 日志与重跑")
    w()
    w("- 重跑/补齐：`python3 analysis/rev/full/run_all_jadx.py`（旧系统/雕刻包）、`run_device_jadx.py`（2026-12-29 补拉 78 包）、`run_unpacked_jadx.py`（360/乐固/漫犀脱壳 dex）；已完成的看 `.done` 标记，自动跳过。")
    w("- 单类反编译配方（大应用/局部看）：`JAVA_OPTS=\"-Xmx480m\" /home/ashm/tools/jadx/bin/jadx -j 1 --no-res --show-bad-code --single-class <FQCN> --single-class-output <dir>/ <dex 或 apk>`。")
    w("- 注意：`/tmp` 是 2.4GB tmpfs，所有产物都在 `analysis/rev/full/`（磁盘）。")
    out = os.path.join(FULL, 'INDEX.md')
    open(out, 'w', encoding='utf-8').write('\n'.join(L) + '\n')
    print("written", out, "sys", len(sys_rows), "xtc", len(xtc_apps), "third", len(third_apps), "tools", len(tools), "nodex", len(nodex))

if __name__ == '__main__':
    main()
