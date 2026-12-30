package com.applisto.appcloner.classes.secondary.util;

import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class PathClassScanner {
    private static final String TAG = PathClassScanner.class.getSimpleName();
    private PathClassLoader mClassLoader;
    private List<DexFile> mDexFiles;

    protected abstract boolean acceptClass(Class<?> cls);

    public PathClassScanner() {
        try {
            this.mClassLoader = getPathClassLoader();
            String str = TAG;
            android.util.Log.i(str, "PathClassScanner; mClassLoader: " + this.mClassLoader);
            try {
                this.mDexFiles = getDexFilesOld(this.mClassLoader);
            } catch (Exception e) {
                this.mDexFiles = getDexFiles(this.mClassLoader);
            }
            String str2 = TAG;
            android.util.Log.i(str2, "PathClassScanner; dexFiles: " + this.mDexFiles);
            if (this.mDexFiles.isEmpty()) {
                this.mClassLoader = getPathClassLoaderAlternative();
                String str3 = TAG;
                android.util.Log.i(str3, "PathClassScanner; mClassLoader: " + this.mClassLoader);
                try {
                    this.mDexFiles = getDexFilesOld(this.mClassLoader);
                } catch (Exception e2) {
                    this.mDexFiles = getDexFiles(this.mClassLoader);
                }
                String str4 = TAG;
                android.util.Log.i(str4, "PathClassScanner; dexFiles: " + this.mDexFiles);
            }
        } catch (Exception e3) {
            android.util.Log.w(TAG, e3);
        }
    }

    public Class<?> findClass() {
        Class<?> clazz;
        try {
            for (DexFile dexFile : this.mDexFiles) {
                Enumeration<String> entries = dexFile.entries();
                while (entries.hasMoreElements()) {
                    String className = entries.nextElement();
                    if (acceptClassName(className) && (clazz = dexFile.loadClass(className, this.mClassLoader)) != null) {
                        try {
                            if (acceptClass(clazz)) {
                                return clazz;
                            }
                        } catch (Exception e) {
                            android.util.Log.w(TAG, e);
                        }
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            android.util.Log.w(TAG, e2);
            return null;
        }
    }

    public Set<Class<?>> findClasses() {
        Class<?> clazz;
        Set<Class<?>> set = new HashSet<>();
        try {
            for (DexFile dexFile : this.mDexFiles) {
                Enumeration<String> entries = dexFile.entries();
                while (entries.hasMoreElements()) {
                    String className = entries.nextElement();
                    if (acceptClassName(className) && (clazz = dexFile.loadClass(className, this.mClassLoader)) != null) {
                        try {
                            if (acceptClass(clazz)) {
                                set.add(clazz);
                            }
                        } catch (Exception e) {
                            android.util.Log.w(TAG, e);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            android.util.Log.w(TAG, e2);
        }
        return set;
    }

    private List<DexFile> getDexFiles(PathClassLoader classLoader) {
        List<DexFile> dexFiles = new ArrayList<>();
        try {
            Field pathListField = classLoader.getClass().getSuperclass().getDeclaredField("pathList");
            pathListField.setAccessible(true);
            Object pathList = pathListField.get(classLoader);
            Field dexElementsField = pathList.getClass().getDeclaredField("dexElements");
            dexElementsField.setAccessible(true);
            Object dexElements = dexElementsField.get(pathList);
            int len = Array.getLength(dexElements);
            for (int n = 0; n < len; n++) {
                Object dexElement = Array.get(dexElements, n);
                Field dexFileField = dexElement.getClass().getDeclaredField("dexFile");
                dexFileField.setAccessible(true);
                DexFile dexFile = (DexFile) dexFileField.get(dexElement);
                if (dexFile != null) {
                    dexFiles.add(dexFile);
                }
            }
        } catch (Exception e) {
            android.util.Log.w(TAG, e);
        }
        return dexFiles;
    }

    private List<DexFile> getDexFilesOld(PathClassLoader classLoader) throws NoSuchFieldException, IllegalAccessException {
        Field f = PathClassLoader.class.getDeclaredField("mDexs");
        f.setAccessible(true);
        DexFile[] dexFile = (DexFile[]) f.get(classLoader);
        return Arrays.asList(dexFile);
    }

    private PathClassLoader getPathClassLoader() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader instanceof PathClassLoader) {
            return (PathClassLoader) contextClassLoader;
        }
        return (PathClassLoader) contextClassLoader.getParent();
    }

    private PathClassLoader getPathClassLoaderAlternative() {
        ClassLoader contextClassLoader = Utils.getApplication().getClassLoader();
        if (contextClassLoader instanceof PathClassLoader) {
            return (PathClassLoader) contextClassLoader;
        }
        return (PathClassLoader) contextClassLoader.getParent();
    }

    protected boolean acceptClassName(String className) {
        return true;
    }
}
