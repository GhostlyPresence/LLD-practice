package strategy.locking;

public interface LockProvider {
    boolean tryLock(String key,String userId,long TTL);
    boolean isLockedBy(String key,String userId);
    boolean isLockExpired(String key);
    void unlock(String key);
}
