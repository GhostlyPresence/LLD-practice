package strategy.lock;

public interface LockProvider {
    public boolean tryLock(String key,String userId,long TTL);
    public boolean isLockedBy(String key, String userId);
    public boolean isLockExpired(String key);
    public void unlock(String key);
}
