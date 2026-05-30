package strategy.locking;

import model.Expiry;

import java.util.HashMap;
import java.util.Map;

public class InMemoryLockProvider implements LockProvider{
    private final Map<String, Expiry> locks;

    public InMemoryLockProvider(){
        locks = new HashMap<>();
    }

    @Override
    public boolean tryLock(String key, String userId, long TTL) {
        if(locks.containsKey(key) && !isLockExpired(key)) return false; // lock already taken
        long now = System.currentTimeMillis();
        locks.put(key,new Expiry(now + TTL,userId));
        return true;
    }

    @Override
    public boolean isLockedBy(String key, String userId) {
        return locks.containsKey(key) && locks.get(key).getOwner().equals(userId);
    }

    @Override
    public boolean isLockExpired(String key) {
        if(!locks.containsKey(key)) return true;
        long now = System.currentTimeMillis();
        long expiryTime = locks.get(key).getExpiryTime();

        return expiryTime < now;

    }

    @Override
    public void unlock(String key) {
        locks.remove(key);
    }
}
