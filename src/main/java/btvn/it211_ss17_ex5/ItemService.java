package btvn.it211_ss17_ex5;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("itemService")
public class ItemService {

    public boolean canBuyItem(String username, UUID itemId) {
        return true;
    }
}
