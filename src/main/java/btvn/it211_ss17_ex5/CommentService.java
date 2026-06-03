package btvn.it211_ss17_ex5;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("commentService")
public class CommentService {

    public boolean isCommentOwner(UUID commentId, String username) {
        return true;
    }
}
