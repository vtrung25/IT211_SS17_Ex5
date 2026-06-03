package btvn.it211_ss17_ex5;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/profile/{username}")
    @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    public String viewProfile(@PathVariable String username) {
        return "Thông tin hồ sơ của user: " + username;
    }

    @PutMapping("/profile/{username}")
    @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    public String updateProfile(@PathVariable String username) {
        return "Hồ sơ của user " + username + " đã được cập nhật.";
    }

    @PostMapping("/items/buy/{itemId}")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN') and @itemService.canBuyItem(authentication.name, #itemId)")
    public String buyItem(@PathVariable UUID itemId) {
        return "Vật phẩm " + itemId + " đã được mua.";
    }

    @GetMapping("/admin/users")
    @Secured("ROLE_ADMIN")
    public String manageUsers() {
        return "Danh sách tài khoản người dùng.";
    }

    @GetMapping("/admin/statistics")
    @Secured("ROLE_ADMIN")
    public String viewStatistics() {
        return "Thống kê hệ thống Game Arcade.";
    }
}
