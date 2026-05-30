package strategy.lock;

import entites.Expiry;

import java.util.concurrent.ConcurrentHashMap;

public class InMemoryLockProvider implements LockProvider {
    private final ConcurrentHashMap<String, Expiry> locks = new ConcurrentHashMap<>();

    @Override
    public boolean tryLock(String key, String userId, long TTL) {
        long now = System.currentTimeMillis();
        if(!locks.containsKey(key) || isLockExpired(key)) {
            locks.put(key,new Expiry(now+TTL,userId));
            return true;
        }
        return false;
    }

    @Override
    public boolean isLockedBy(String key, String userId) {
        return locks.containsKey(key) && locks.get(key).getOwner().equals(userId);
    }

    @Override
    public boolean isLockExpired(String key) {
        long now = System.currentTimeMillis();
        if(locks.containsKey(key)) {
            Expiry expiry = locks.get(key);
            return expiry.getExpiryTime() < now;
        }
        return true;
    }

    @Override
    public void unlock(String key) {
        locks.remove(key);
    }
}
