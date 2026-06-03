package btvn.it211_ss17_ex5;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/games")
public class GameController {

    @PostMapping("/{gameId}/play")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN')")
    public String playGame(@PathVariable UUID gameId) {
        return "Người dùng đã bắt đầu chơi game: " + gameId;
    }

    @PostMapping("/{gameId}/comments")
    @PreAuthorize("hasAnyRole('PLAYER', 'GAME_MODERATOR', 'ADMIN')")
    public String createComment(@PathVariable UUID gameId) {
        return "Bình luận đã được gửi cho game: " + gameId;
    }

    @PutMapping("/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String updateGame(@PathVariable UUID gameId) {
        return "Game " + gameId + " đã được chỉnh sửa bởi Moderator hoặc Admin.";
    }

    @DeleteMapping("/{gameId}")
    @Secured({"ROLE_GAME_MODERATOR", "ROLE_ADMIN"})
    public String deleteGame(@PathVariable UUID gameId) {
        return "Game " + gameId + " đã được xóa bởi Moderator hoặc Admin.";
    }

    @PutMapping("/comments/{commentId}")
    @PreAuthorize("hasRole('ADMIN') or @commentService.isCommentOwner(#commentId, authentication.name)")
    public String updateOwnComment(@PathVariable UUID commentId) {
        return "Bình luận " + commentId + " đã được cập nhật.";
    }

    @DeleteMapping("/comments/{commentId}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('GAME_MODERATOR') or @commentService.isCommentOwner(#commentId, authentication.name)")
    public String deleteComment(@PathVariable UUID commentId) {
        return "Bình luận " + commentId + " đã được xóa.";
    }
}
