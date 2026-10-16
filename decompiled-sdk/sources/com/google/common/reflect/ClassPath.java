package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ClassPath {
    private static final java.lang.String CLASS_FILE_NAME_EXTENSION = ".class";
    private final com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ResourceInfo> resources;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.reflect.ClassPath.class.getName());
    private static final com.google.common.base.Predicate<com.google.common.reflect.ClassPath.ClassInfo> IS_TOP_LEVEL = new com.google.common.base.Predicate<com.google.common.reflect.ClassPath.ClassInfo>() { // from class: com.google.common.reflect.ClassPath.1
        @Override // com.google.common.base.Predicate
        public boolean apply(com.google.common.reflect.ClassPath.ClassInfo info) {
            return info.className.indexOf(36) == -1;
        }
    };
    private static final com.google.common.base.Splitter CLASS_PATH_ATTRIBUTE_SEPARATOR = com.google.common.base.Splitter.on(" ").omitEmptyStrings();

    private ClassPath(com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ResourceInfo> resources) {
        this.resources = resources;
    }

    public static com.google.common.reflect.ClassPath from(java.lang.ClassLoader classloader) throws java.io.IOException {
        com.google.common.reflect.ClassPath.DefaultScanner scanner = new com.google.common.reflect.ClassPath.DefaultScanner();
        scanner.scan(classloader);
        return new com.google.common.reflect.ClassPath(scanner.getResources());
    }

    public com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ResourceInfo> getResources() {
        return this.resources;
    }

    public com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ClassInfo> getAllClasses() {
        return com.google.common.collect.FluentIterable.from(this.resources).filter(com.google.common.reflect.ClassPath.ClassInfo.class).toSet();
    }

    public com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ClassInfo> getTopLevelClasses() {
        return com.google.common.collect.FluentIterable.from(this.resources).filter(com.google.common.reflect.ClassPath.ClassInfo.class).filter(IS_TOP_LEVEL).toSet();
    }

    public com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ClassInfo> getTopLevelClasses(java.lang.String packageName) {
        com.google.common.base.Preconditions.checkNotNull(packageName);
        com.google.common.collect.ImmutableSet.Builder<com.google.common.reflect.ClassPath.ClassInfo> builder = com.google.common.collect.ImmutableSet.builder();
        com.google.common.collect.UnmodifiableIterator<com.google.common.reflect.ClassPath.ClassInfo> it = getTopLevelClasses().iterator();
        while (it.hasNext()) {
            com.google.common.reflect.ClassPath.ClassInfo classInfo = it.next();
            if (classInfo.getPackageName().equals(packageName)) {
                builder.add((com.google.common.collect.ImmutableSet.Builder<com.google.common.reflect.ClassPath.ClassInfo>) classInfo);
            }
        }
        return builder.build();
    }

    public com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ClassInfo> getTopLevelClassesRecursive(java.lang.String packageName) {
        com.google.common.base.Preconditions.checkNotNull(packageName);
        java.lang.String packagePrefix = new java.lang.StringBuilder(java.lang.String.valueOf(packageName).length() + 1).append(packageName).append('.').toString();
        com.google.common.collect.ImmutableSet.Builder<com.google.common.reflect.ClassPath.ClassInfo> builder = com.google.common.collect.ImmutableSet.builder();
        com.google.common.collect.UnmodifiableIterator<com.google.common.reflect.ClassPath.ClassInfo> it = getTopLevelClasses().iterator();
        while (it.hasNext()) {
            com.google.common.reflect.ClassPath.ClassInfo classInfo = it.next();
            if (classInfo.getName().startsWith(packagePrefix)) {
                builder.add((com.google.common.collect.ImmutableSet.Builder<com.google.common.reflect.ClassPath.ClassInfo>) classInfo);
            }
        }
        return builder.build();
    }

    public static class ResourceInfo {
        private final java.io.File file;
        final java.lang.ClassLoader loader;
        private final java.lang.String resourceName;

        static com.google.common.reflect.ClassPath.ResourceInfo of(java.io.File file, java.lang.String resourceName, java.lang.ClassLoader loader) {
            if (resourceName.endsWith(com.google.common.reflect.ClassPath.CLASS_FILE_NAME_EXTENSION)) {
                return new com.google.common.reflect.ClassPath.ClassInfo(file, resourceName, loader);
            }
            return new com.google.common.reflect.ClassPath.ResourceInfo(file, resourceName, loader);
        }

        ResourceInfo(java.io.File file, java.lang.String resourceName, java.lang.ClassLoader loader) {
            this.file = (java.io.File) com.google.common.base.Preconditions.checkNotNull(file);
            this.resourceName = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(resourceName);
            this.loader = (java.lang.ClassLoader) com.google.common.base.Preconditions.checkNotNull(loader);
        }

        public final java.net.URL url() {
            java.net.URL url = this.loader.getResource(this.resourceName);
            if (url == null) {
                throw new java.util.NoSuchElementException(this.resourceName);
            }
            return url;
        }

        public final com.google.common.io.ByteSource asByteSource() {
            return com.google.common.io.Resources.asByteSource(url());
        }

        public final com.google.common.io.CharSource asCharSource(java.nio.charset.Charset charset) {
            return com.google.common.io.Resources.asCharSource(url(), charset);
        }

        public final java.lang.String getResourceName() {
            return this.resourceName;
        }

        final java.io.File getFile() {
            return this.file;
        }

        public int hashCode() {
            return this.resourceName.hashCode();
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.google.common.reflect.ClassPath.ResourceInfo)) {
                return false;
            }
            com.google.common.reflect.ClassPath.ResourceInfo that = (com.google.common.reflect.ClassPath.ResourceInfo) obj;
            return this.resourceName.equals(that.resourceName) && this.loader == that.loader;
        }

        public java.lang.String toString() {
            return this.resourceName;
        }
    }

    public static final class ClassInfo extends com.google.common.reflect.ClassPath.ResourceInfo {
        private final java.lang.String className;

        ClassInfo(java.io.File file, java.lang.String resourceName, java.lang.ClassLoader loader) {
            super(file, resourceName, loader);
            this.className = com.google.common.reflect.ClassPath.getClassName(resourceName);
        }

        public java.lang.String getPackageName() {
            return com.google.common.reflect.Reflection.getPackageName(this.className);
        }

        public java.lang.String getSimpleName() {
            int lastDollarSign = this.className.lastIndexOf(36);
            if (lastDollarSign != -1) {
                java.lang.String innerClassName = this.className.substring(lastDollarSign + 1);
                return com.google.common.base.CharMatcher.inRange('0', '9').trimLeadingFrom(innerClassName);
            }
            java.lang.String packageName = getPackageName();
            if (packageName.isEmpty()) {
                return this.className;
            }
            return this.className.substring(packageName.length() + 1);
        }

        public java.lang.String getName() {
            return this.className;
        }

        public java.lang.Class<?> load() {
            try {
                return this.loader.loadClass(this.className);
            } catch (java.lang.ClassNotFoundException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        @Override // com.google.common.reflect.ClassPath.ResourceInfo
        public java.lang.String toString() {
            return this.className;
        }
    }

    static abstract class Scanner {
        private final java.util.Set<java.io.File> scannedUris = com.google.common.collect.Sets.newConcurrentHashSet();

        protected abstract void scanResource(com.google.common.reflect.ClassPath.ResourceInfo resourceInfo) throws java.io.IOException;

        Scanner() {
        }

        public final void scan(java.lang.ClassLoader classloader) throws java.io.IOException {
            com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<java.io.File, java.lang.ClassLoader>> it = getClassPathEntries(classloader).entrySet().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<java.io.File, java.lang.ClassLoader> entry = it.next();
                scan(entry.getKey(), entry.getValue());
            }
        }

        final void scan(java.io.File file, java.lang.ClassLoader classloader) throws java.io.IOException {
            if (this.scannedUris.add(file.getCanonicalFile())) {
                scanFrom(file, classloader);
            }
        }

        protected void scanFrom(java.io.File file, java.lang.ClassLoader classloader) throws java.io.IOException {
            try {
                if (!file.exists()) {
                    return;
                }
                if (file.isDirectory()) {
                    scanDirectory(classloader, file);
                } else {
                    scanJar(file, classloader);
                }
            } catch (java.lang.SecurityException e) {
                java.util.logging.Logger logger = com.google.common.reflect.ClassPath.logger;
                java.lang.String strValueOf = java.lang.String.valueOf(file);
                java.lang.String strValueOf2 = java.lang.String.valueOf(e);
                logger.warning(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 16 + java.lang.String.valueOf(strValueOf2).length()).append("Cannot access ").append(strValueOf).append(": ").append(strValueOf2).toString());
            }
        }

        private void scanJar(java.io.File file, java.lang.ClassLoader classloader) throws java.io.IOException {
            try {
                java.util.jar.JarFile jarFile = new java.util.jar.JarFile(file);
                try {
                    com.google.common.collect.UnmodifiableIterator<java.io.File> it = getClassPathFromManifest(file, jarFile.getManifest()).iterator();
                    while (it.hasNext()) {
                        java.io.File path = it.next();
                        scan(path, classloader);
                    }
                    scanJarFile(classloader, jarFile);
                    try {
                        jarFile.close();
                    } catch (java.io.IOException e) {
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        jarFile.close();
                    } catch (java.io.IOException e2) {
                    }
                    throw th;
                }
            } catch (java.io.IOException e3) {
            }
        }

        static com.google.common.collect.ImmutableSet<java.io.File> getClassPathFromManifest(java.io.File jarFile, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.jar.Manifest manifest) {
            if (manifest == null) {
                return com.google.common.collect.ImmutableSet.of();
            }
            com.google.common.collect.ImmutableSet.Builder<java.io.File> builder = com.google.common.collect.ImmutableSet.builder();
            java.lang.String classpathAttribute = manifest.getMainAttributes().getValue(java.util.jar.Attributes.Name.CLASS_PATH.toString());
            if (classpathAttribute != null) {
                for (java.lang.String path : com.google.common.reflect.ClassPath.CLASS_PATH_ATTRIBUTE_SEPARATOR.split(classpathAttribute)) {
                    try {
                        java.net.URL url = getClassPathEntry(jarFile, path);
                        if (url.getProtocol().equals("file")) {
                            builder.add((com.google.common.collect.ImmutableSet.Builder<java.io.File>) com.google.common.reflect.ClassPath.toFile(url));
                        }
                    } catch (java.net.MalformedURLException e) {
                        java.util.logging.Logger logger = com.google.common.reflect.ClassPath.logger;
                        java.lang.String strValueOf = java.lang.String.valueOf(path);
                        logger.warning(strValueOf.length() != 0 ? "Invalid Class-Path entry: ".concat(strValueOf) : new java.lang.String("Invalid Class-Path entry: "));
                    }
                }
            }
            return builder.build();
        }

        static com.google.common.collect.ImmutableMap<java.io.File, java.lang.ClassLoader> getClassPathEntries(java.lang.ClassLoader classloader) {
            java.util.LinkedHashMap<java.io.File, java.lang.ClassLoader> entries = com.google.common.collect.Maps.newLinkedHashMap();
            java.lang.ClassLoader parent = classloader.getParent();
            if (parent != null) {
                entries.putAll(getClassPathEntries(parent));
            }
            com.google.common.collect.UnmodifiableIterator<java.net.URL> it = getClassLoaderUrls(classloader).iterator();
            while (it.hasNext()) {
                java.net.URL url = it.next();
                if (url.getProtocol().equals("file")) {
                    java.io.File file = com.google.common.reflect.ClassPath.toFile(url);
                    if (!entries.containsKey(file)) {
                        entries.put(file, classloader);
                    }
                }
            }
            return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) entries);
        }

        private static com.google.common.collect.ImmutableList<java.net.URL> getClassLoaderUrls(java.lang.ClassLoader classloader) {
            if (classloader instanceof java.net.URLClassLoader) {
                return com.google.common.collect.ImmutableList.copyOf(((java.net.URLClassLoader) classloader).getURLs());
            }
            if (classloader.equals(java.lang.ClassLoader.getSystemClassLoader())) {
                return parseJavaClassPath();
            }
            return com.google.common.collect.ImmutableList.of();
        }

        static com.google.common.collect.ImmutableList<java.net.URL> parseJavaClassPath() {
            com.google.common.collect.ImmutableList.Builder<java.net.URL> urls = com.google.common.collect.ImmutableList.builder();
            for (java.lang.String entry : com.google.common.base.Splitter.on(com.google.common.base.StandardSystemProperty.PATH_SEPARATOR.value()).split(com.google.common.base.StandardSystemProperty.JAVA_CLASS_PATH.value())) {
                try {
                    try {
                        urls.add((com.google.common.collect.ImmutableList.Builder<java.net.URL>) new java.io.File(entry).toURI().toURL());
                    } catch (java.lang.SecurityException e) {
                        urls.add((com.google.common.collect.ImmutableList.Builder<java.net.URL>) new java.net.URL("file", (java.lang.String) null, new java.io.File(entry).getAbsolutePath()));
                    }
                } catch (java.net.MalformedURLException e2) {
                    java.util.logging.Logger logger = com.google.common.reflect.ClassPath.logger;
                    java.util.logging.Level level = java.util.logging.Level.WARNING;
                    java.lang.String strValueOf = java.lang.String.valueOf(entry);
                    logger.log(level, strValueOf.length() != 0 ? "malformed classpath entry: ".concat(strValueOf) : new java.lang.String("malformed classpath entry: "), (java.lang.Throwable) e2);
                }
            }
            return urls.build();
        }

        static java.net.URL getClassPathEntry(java.io.File jarFile, java.lang.String path) throws java.net.MalformedURLException {
            return new java.net.URL(jarFile.toURI().toURL(), path);
        }

        void scanJarFile(java.lang.ClassLoader classloader, java.util.jar.JarFile file) throws java.io.IOException {
            java.util.Enumeration<java.util.jar.JarEntry> entries = file.entries();
            while (entries.hasMoreElements()) {
                java.util.jar.JarEntry entry = entries.nextElement();
                if (!entry.isDirectory() && !entry.getName().equals("META-INF/MANIFEST.MF")) {
                    scanResource(com.google.common.reflect.ClassPath.ResourceInfo.of(new java.io.File(file.getName()), entry.getName(), classloader));
                }
            }
        }

        private void scanDirectory(java.lang.ClassLoader classloader, java.io.File directory) throws java.io.IOException {
            java.util.Set<java.io.File> currentPath = new java.util.HashSet<>();
            currentPath.add(directory.getCanonicalFile());
            scanDirectory(directory, classloader, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE, currentPath);
        }

        private void scanDirectory(java.io.File directory, java.lang.ClassLoader classloader, java.lang.String packagePrefix, java.util.Set<java.io.File> currentPath) throws java.io.IOException {
            java.io.File[] files = directory.listFiles();
            if (files == null) {
                java.util.logging.Logger logger = com.google.common.reflect.ClassPath.logger;
                java.lang.String strValueOf = java.lang.String.valueOf(directory);
                logger.warning(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 22).append("Cannot read directory ").append(strValueOf).toString());
                return;
            }
            for (java.io.File f : files) {
                java.lang.String name = f.getName();
                if (f.isDirectory()) {
                    java.io.File deref = f.getCanonicalFile();
                    if (currentPath.add(deref)) {
                        scanDirectory(deref, classloader, new java.lang.StringBuilder(java.lang.String.valueOf(packagePrefix).length() + 1 + java.lang.String.valueOf(name).length()).append(packagePrefix).append(name).append("/").toString(), currentPath);
                        currentPath.remove(deref);
                    }
                } else {
                    java.lang.String strValueOf2 = java.lang.String.valueOf(packagePrefix);
                    java.lang.String strValueOf3 = java.lang.String.valueOf(name);
                    java.lang.String resourceName = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new java.lang.String(strValueOf2);
                    if (!resourceName.equals("META-INF/MANIFEST.MF")) {
                        scanResource(com.google.common.reflect.ClassPath.ResourceInfo.of(f, resourceName, classloader));
                    }
                }
            }
        }
    }

    static final class DefaultScanner extends com.google.common.reflect.ClassPath.Scanner {
        private final com.google.common.collect.SetMultimap<java.lang.ClassLoader, com.google.common.reflect.ClassPath.ResourceInfo> resources = com.google.common.collect.MultimapBuilder.hashKeys().linkedHashSetValues().build();

        DefaultScanner() {
        }

        com.google.common.collect.ImmutableSet<com.google.common.reflect.ClassPath.ResourceInfo> getResources() {
            return com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) this.resources.values());
        }

        @Override // com.google.common.reflect.ClassPath.Scanner
        protected void scanResource(com.google.common.reflect.ClassPath.ResourceInfo resource) {
            this.resources.put(resource.loader, resource);
        }
    }

    static java.lang.String getClassName(java.lang.String filename) {
        int classNameEnd = filename.length() - CLASS_FILE_NAME_EXTENSION.length();
        return filename.substring(0, classNameEnd).replace('/', '.');
    }

    static java.io.File toFile(java.net.URL url) {
        com.google.common.base.Preconditions.checkArgument(url.getProtocol().equals("file"));
        try {
            return new java.io.File(url.toURI());
        } catch (java.net.URISyntaxException e) {
            return new java.io.File(url.getPath());
        }
    }
}
