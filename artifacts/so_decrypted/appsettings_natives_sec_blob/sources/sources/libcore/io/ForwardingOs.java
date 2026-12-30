package libcore.io;

import android.system.ErrnoException;
import android.system.StructAddrinfo;
import android.system.StructFlock;
import android.system.StructGroupReq;
import android.system.StructGroupSourceReq;
import android.system.StructLinger;
import android.system.StructPasswd;
import android.system.StructPollfd;
import android.system.StructStat;
import android.system.StructStatVfs;
import android.system.StructTimeval;
import android.system.StructUcred;
import android.system.StructUtsname;
import android.util.MutableInt;
import android.util.MutableLong;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ForwardingOs implements Os {
    protected final Os os;

    public ForwardingOs(Os os) {
        this.os = os;
    }

    public FileDescriptor accept(FileDescriptor fd, SocketAddress peerAddress) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public boolean access(String path, int mode) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public InetAddress[] android_getaddrinfo(String node, StructAddrinfo hints, int netId) {
        throw new UnsupportedOperationException();
    }

    public void bind(FileDescriptor fd, InetAddress address, int port) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public void bind(FileDescriptor fd, SocketAddress address) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public void chmod(String path, int mode) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void chown(String path, int uid, int gid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void close(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void connect(FileDescriptor fd, InetAddress address, int port) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public void connect(FileDescriptor fd, SocketAddress address) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public FileDescriptor dup(FileDescriptor oldFd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public FileDescriptor dup2(FileDescriptor oldFd, int newFd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public String[] environ() {
        throw new UnsupportedOperationException();
    }

    public void execv(String filename, String[] argv) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void execve(String filename, String[] argv, String[] envp) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void fchmod(FileDescriptor fd, int mode) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void fchown(FileDescriptor fd, int uid, int gid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int fcntlFlock(FileDescriptor fd, int cmd, StructFlock arg) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int fcntlInt(FileDescriptor fd, int cmd, int arg) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int fcntlVoid(FileDescriptor fd, int cmd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void fdatasync(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructStat fstat(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructStatVfs fstatvfs(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void fsync(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void ftruncate(FileDescriptor fd, long length) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public String gai_strerror(int error) {
        throw new UnsupportedOperationException();
    }

    public int getegid() {
        throw new UnsupportedOperationException();
    }

    public int geteuid() {
        throw new UnsupportedOperationException();
    }

    public int getgid() {
        throw new UnsupportedOperationException();
    }

    public String getenv(String name) {
        throw new UnsupportedOperationException();
    }

    public String getnameinfo(InetAddress address, int flags) {
        throw new UnsupportedOperationException();
    }

    public SocketAddress getpeername(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int getpgid(int pid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int getpid() {
        throw new UnsupportedOperationException();
    }

    public int getppid() {
        throw new UnsupportedOperationException();
    }

    public StructPasswd getpwnam(String name) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructPasswd getpwuid(int uid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public SocketAddress getsockname(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int getsockoptByte(FileDescriptor fd, int level, int option) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public InetAddress getsockoptInAddr(FileDescriptor fd, int level, int option) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int getsockoptInt(FileDescriptor fd, int level, int option) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructLinger getsockoptLinger(FileDescriptor fd, int level, int option) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructTimeval getsockoptTimeval(FileDescriptor fd, int level, int option) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructUcred getsockoptUcred(FileDescriptor fd, int level, int option) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int gettid() {
        throw new UnsupportedOperationException();
    }

    public int getuid() {
        throw new UnsupportedOperationException();
    }

    public int getxattr(String path, String name, byte[] outValue) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public String if_indextoname(int index) {
        throw new UnsupportedOperationException();
    }

    public InetAddress inet_pton(int family, String address) {
        throw new UnsupportedOperationException();
    }

    public InetAddress ioctlInetAddress(FileDescriptor fd, int cmd, String interfaceName) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int ioctlInt(FileDescriptor fd, int cmd, MutableInt arg) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public boolean isatty(FileDescriptor fd) {
        throw new UnsupportedOperationException();
    }

    public void kill(int pid, int signal) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void lchown(String path, int uid, int gid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void link(String oldPath, String newPath) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void listen(FileDescriptor fd, int backlog) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public long lseek(FileDescriptor fd, long offset, int whence) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructStat lstat(String path) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void mincore(long address, long byteCount, byte[] vector) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void mkdir(String path, int mode) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void mkfifo(String path, int mode) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void mlock(long address, long byteCount) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public long mmap(long address, long byteCount, int prot, int flags, FileDescriptor fd, long offset) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void msync(long address, long byteCount, int flags) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void munlock(long address, long byteCount) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void munmap(long address, long byteCount) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public FileDescriptor open(String path, int flags, int mode) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public FileDescriptor[] pipe2(int flags) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int poll(StructPollfd[] fds, int timeoutMs) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void posix_fallocate(FileDescriptor fd, long offset, long length) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int prctl(int option, long arg2, long arg3, long arg4, long arg5) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int pread(FileDescriptor fd, ByteBuffer buffer, long offset) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int pread(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount, long offset) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int pwrite(FileDescriptor fd, ByteBuffer buffer, long offset) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int pwrite(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount, long offset) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int read(FileDescriptor fd, ByteBuffer buffer) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int read(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public String readlink(String path) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int readv(FileDescriptor fd, Object[] buffers, int[] offsets, int[] byteCounts) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int recvfrom(FileDescriptor fd, ByteBuffer buffer, int flags, InetSocketAddress srcAddress) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public int recvfrom(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount, int flags, InetSocketAddress srcAddress) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public void remove(String path) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void removexattr(String path, String name) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void rename(String oldPath, String newPath) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public long sendfile(FileDescriptor outFd, FileDescriptor inFd, MutableLong inOffset, long byteCount) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int sendto(FileDescriptor fd, ByteBuffer buffer, int flags, InetAddress inetAddress, int port) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public int sendto(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount, int flags, InetAddress inetAddress, int port) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public int sendto(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount, int flags, SocketAddress address) throws ErrnoException, SocketException {
        throw new UnsupportedOperationException();
    }

    public void setegid(int egid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setenv(String name, String value, boolean overwrite) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void seteuid(int euid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setgid(int gid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setpgid(int pid, int pgid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setregid(int rgid, int egid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setreuid(int ruid, int euid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int setsid() throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptByte(FileDescriptor fd, int level, int option, int value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptIfreq(FileDescriptor fd, int level, int option, String value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptInt(FileDescriptor fd, int level, int option, int value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptIpMreqn(FileDescriptor fd, int level, int option, int value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptGroupReq(FileDescriptor fd, int level, int option, StructGroupReq value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptGroupSourceReq(FileDescriptor fd, int level, int option, StructGroupSourceReq value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptLinger(FileDescriptor fd, int level, int option, StructLinger value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setsockoptTimeval(FileDescriptor fd, int level, int option, StructTimeval value) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setuid(int uid) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void setxattr(String path, String name, byte[] value, int flags) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void shutdown(FileDescriptor fd, int how) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public FileDescriptor socket(int domain, int type, int protocol) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void socketpair(int domain, int type, int protocol, FileDescriptor fd1, FileDescriptor fd2) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructStat stat(String path) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public StructStatVfs statvfs(String path) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public String strerror(int errno) {
        throw new UnsupportedOperationException();
    }

    public String strsignal(int signal) {
        throw new UnsupportedOperationException();
    }

    public void symlink(String oldPath, String newPath) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public long sysconf(int name) {
        throw new UnsupportedOperationException();
    }

    public void tcdrain(FileDescriptor fd) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void tcsendbreak(FileDescriptor fd, int duration) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int umask(int mask) {
        throw new UnsupportedOperationException();
    }

    public StructUtsname uname() {
        throw new UnsupportedOperationException();
    }

    public void unlink(String pathname) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public void unsetenv(String name) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int waitpid(int pid, MutableInt status, int options) throws ErrnoException {
        throw new UnsupportedOperationException();
    }

    public int write(FileDescriptor fd, ByteBuffer buffer) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int write(FileDescriptor fd, byte[] bytes, int byteOffset, int byteCount) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }

    public int writev(FileDescriptor fd, Object[] buffers, int[] offsets, int[] byteCounts) throws ErrnoException, InterruptedIOException {
        throw new UnsupportedOperationException();
    }
}
