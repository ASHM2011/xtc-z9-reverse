#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Generate per-app CODE_MAP.md (components, entry points, package/class stats, notable classes)."""
import os, re, glob, json, collections

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
SYS = os.path.join(ROOT, "analysis/rev/sys")
CARVED = os.path.join(ROOT, "analysis/carved_ud")

TAGS = ('activity', 'activity-alias', 'service', 'receiver', 'provider')
NOTABLE = re.compile(r'(Pay|Password|Root|Security|Upload|HttpDns|Monitor|Screenshot|AntiAddiction|Clipboard|Install|Update|Revive|KeepAlive|WebView|Socket|Mqtt|Location|Camera|Record|Sms|Login|Account|Sync|Backup|Provider|Shell|Native|Jni|Encrypt|Decrypt|Token|Sign)', re.I)

def parse_components(path):
    if not os.path.exists(path):
        return []
    lines = open(path, errors='replace').read().splitlines()
    stack = []  # (indent, tag, attrs, children_names)
    comps = []
    def close_until(indent):
        while stack and stack[-1][0] >= indent:
            ind, tag, attrs, kids = stack.pop()
            if tag in TAGS:
                comps.append({'tag': tag, 'attrs': attrs, 'kids': kids})
            elif stack:
                if tag in ('action', 'category'):
                    nm = attrs.get('name', '')
                    if nm:
                        stack[-1][3].append((tag, nm))
                if kids:
                    stack[-1][3].extend(kids)
    for raw in lines:
        s = raw.strip()
        if not s:
            continue
        ind = len(raw) - len(raw.lstrip(' '))
        if s.startswith('E: '):
            m = re.match(r'E: ([\w-]+)', s)
            tag = m.group(1) if m else ''
            if tag == 'application':
                # application doesn't nest components in jadx? actually it does; don't treat as comp
                close_until(ind)
                stack.append((ind, 'application', {}, []))
                continue
            close_until(ind)
            stack.append((ind, tag, {}, []))
        elif s.startswith('A: ') and stack:
            a = re.match(r'A: .*:([A-Za-z0-9_-]+)\(0x[0-9a-f]+\)=(.*)$', s)
            if a:
                k, v = a.group(1), a.group(2).strip()
                mm = re.match(r'"([^"]*)"', v)
                v = mm.group(1) if mm else v
                stack[-1][2].setdefault(k, v)
    close_until(-1)
    out = []
    for c in reversed(comps):
        at = c['attrs']; nm = at.get('name', '')
        if not nm:
            continue
        ex = at.get('exported', '')
        hasif = any(k == 'action' for k, _ in c['kids'])
        isexp = True if ex == 'true' else (False if ex == 'false' else hasif)
        perm = at.get('permission', '')
        actions = [v for k, v in c['kids'] if k == 'action']
        launcher = 'android.intent.action.MAIN' in actions and any(v == 'android.intent.category.LAUNCHER' for k, v in c['kids'] if k == 'category')
        out.append(dict(tag=c['tag'], name=nm, isexp=isexp, perm=perm, actions=actions, launcher=launcher))
    return out

def pkg_stats(src):
    files = glob.glob(os.path.join(src, '**', '*.java'), recursive=True)
    cnt = collections.Counter()
    for f in files:
        rel = os.path.relpath(f, src)
        parts = rel.split(os.sep)
        if len(parts) >= 2:
            key = '.'.join(parts[:min(3, len(parts)-1)])
            cnt[key] += 1
        else:
            cnt['(default)'] += 1
    return len(files), cnt

def build_one(name, pkg, ver, label, src, manifest_path, path_str):
    comps = parse_components(manifest_path)
    nj, cnt = pkg_stats(src)
    groups = collections.defaultdict(list)
    for c in comps:
        groups[c['tag']].append(c)
    launchers = [c['name'] for c in comps if c['launcher']]
    no_perm_exp = [c for c in comps if c['isexp'] and not c['perm']]
    notable = []
    for f in glob.glob(os.path.join(src, '**', '*.java'), recursive=True):
        base = os.path.basename(f)
        if base.endswith('.java') and NOTABLE.search(base):
            rel = os.path.relpath(f, src).replace(os.sep, '.')[:-5]
            notable.append(rel)
    L = []
    L.append(f"# CODE_MAP · {name}")
    L.append("")
    L.append(f"- 包名：`{pkg}`")
    L.append(f"- 版本：`{ver}` ｜ 应用名：{label}")
    L.append(f"- 源码目录：`{path_str}`")
    L.append(f"- java 文件数：{nj}")
    L.append("")
    L.append("## 入口 / 组件")
    if launchers:
        L.append(f"- **LAUNCHER Activity**：{', '.join('`'+x+'`' for x in launchers[:10])}")
    else:
        L.append("- LAUNCHER Activity：无（系统服务型/无界面，或静态注册被剥离）")
    for tag in TAGS:
        arr = groups.get(tag, [])
        if not arr:
            continue
        L.append("")
        L.append(f"### {tag}（{len(arr)}）")
        exp = [c for c in arr if c['isexp']]
        L.append(f"- 导出：{len(exp)}，其中无权限保护：{sum(1 for c in arr if c['isexp'] and not c['perm'])}")
        for c in arr[:60]:
            flags = []
            if c['isexp']:
                flags.append('exported')
            if c['perm']:
                flags.append(f"perm={c['perm'].split('.')[-1]}")
            tail = f" [{', '.join(flags)}]" if flags else ""
            acts = f" actions={','.join(a.split('.')[-1] for a in c['actions'][:3])}" if c['actions'] else ""
            L.append(f"- `{c['name']}`{tail}{acts}")
        if len(arr) > 60:
            L.append(f"- … 其余 {len(arr)-60} 个见 manifest.txt")
    L.append("")
    L.append("## 包结构（Top 25）")
    for k, v in cnt.most_common(25):
        L.append(f"- `{k}`：{v}")
    L.append("")
    L.append("## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）")
    for x in sorted(notable)[:60]:
        L.append(f"- `{x}`")
    L.append("")
    open(os.path.join(os.path.dirname(src), 'CODE_MAP.md'), 'w', encoding='utf-8').write('\n'.join(L) + '\n')
    return nj

def main():
    n = 0
    # sys
    for d in sorted(os.listdir(SYS)):
        p = os.path.join(SYS, d)
        src = os.path.join(FULL, 'sys', d, 'sources')
        if not os.path.isdir(src):
            continue
        pkg = ver = label = ''
        bf = os.path.join(p, 'badging.txt')
        if os.path.exists(bf):
            t = open(bf, errors='replace').read()
            m = re.search(r"^package: name='([^']*)'.*?versionName='([^']*)'", t, re.M)
            if m:
                pkg, ver = m.group(1), m.group(2)
            m2 = re.search(r"^application-label:'([^']*)'", t, re.M)
            if m2:
                label = m2.group(1)
        if d == 'XTCService' and not pkg:
            pkg, ver, label = 'com.xtc.xws', '11.3.17', 'XTCService'
            mp = '/tmp/xws_manifest.txt'
        else:
            mp = os.path.join(p, 'manifest.txt')
        build_one(d, pkg, ver, label, src, mp if os.path.exists(mp) else os.path.join(p, 'manifest.txt'), f"sys/{d}/sources")
        n += 1
    # apps
    for d in sorted(os.listdir(os.path.join(FULL, 'apps'))):
        base = os.path.join(FULL, 'apps', d)
        src = os.path.join(base, 'sources')
        if not os.path.isdir(src):
            continue
        if os.path.exists(os.path.join(base, 'CODE_MAP.md')):
            continue  # 已生成的旧应用跳过，只补 2026-12-29 新增 78 包
        pkg = ver = label = ''
        bf = os.path.join(base, 'badging.txt')
        if os.path.exists(bf):
            t = open(bf, errors='replace').read()
            m = re.search(r"^package: name='([^']*)'.*?versionName='([^']*)'", t, re.M)
            if m:
                pkg, ver = m.group(1), m.group(2)
            m2 = re.search(r"^application-label:'([^']*)'", t, re.M)
            if m2:
                label = m2.group(1)
        build_one(d, pkg, ver, label, src, os.path.join(base, 'manifest.txt'), f"apps/{d}/sources")
        n += 1
    print("code maps:", n)

if __name__ == '__main__':
    main()
