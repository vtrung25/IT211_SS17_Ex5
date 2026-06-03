# Phần 1 - Phân tích logic

Trong nền tảng Game Arcade trực tuyến, việc bảo mật cần kết hợp cả hai lớp: phân quyền theo URL trong `SecurityConfig` và phân quyền cấp phương thức bằng `@PreAuthorize` hoặc `@Secured`.

Phân quyền theo URL nên được dùng cho các nhóm API rõ ràng, có quy tắc tổng quát. Ví dụ: `/admin/**` chỉ dành cho ADMIN, `/moderator/**` dành cho GAME_MODERATOR hoặc ADMIN, còn các API như `/games/play`, `/items/buy`, `/comments` yêu cầu người dùng đã đăng nhập. Cách này giúp chặn request ngay từ tầng filter của Spring Security trước khi đi vào controller. Nhờ đó hệ thống an toàn hơn, dễ quản lý hơn và tránh việc người dùng không có quyền truy cập vào các nhóm API nhạy cảm.

Tuy nhiên, phân quyền theo URL chưa đủ linh hoạt trong các tình huống cần kiểm tra điều kiện chi tiết. Ví dụ: người chơi chỉ được sửa bình luận của chính mình, moderator chỉ được kiểm duyệt nội dung trong game mình phụ trách, hoặc admin có toàn quyền. Những logic này phụ thuộc vào dữ liệu đầu vào như `commentId`, `gameId`, `username`, nên cần dùng phân quyền cấp phương thức.

`@Secured` phù hợp với các trường hợp đơn giản, chỉ cần kiểm tra role. Ví dụ: chỉ ADMIN được xem thống kê hệ thống hoặc chỉ GAME_MODERATOR được xóa game. Annotation này dễ đọc, dễ hiểu nhưng không xử lý tốt điều kiện phức tạp.

`@PreAuthorize` linh hoạt hơn vì hỗ trợ SpEL. Nó có thể kiểm tra role, gọi service, so sánh dữ liệu đầu vào với người dùng đang đăng nhập. Ví dụ: `@PreAuthorize("hasRole('ADMIN') or @commentService.isOwner(#commentId, authentication.name)")` cho phép admin hoặc chủ sở hữu bình luận được sửa bình luận.

Vì vậy, giải pháp tối ưu là dùng `SecurityConfig` để bảo vệ theo nhóm URL ở mức tổng quát, sau đó dùng `@PreAuthorize` và `@Secured` trong controller/service để kiểm tra quyền chi tiết. Cách kết hợp này giúp hệ thống vừa an toàn, vừa dễ mở rộng khi thêm game, tính năng hoặc vai trò mới.
