package huan.backend.enums;

import lombok.Getter;

@Getter
public enum ErrorCode {
    INTERNAL_SERVER_ERROR(500, "Lỗi hệ thống"),
    USER_EXISTED(400, "Tài khoản đã tồn tại"),
    USER_NOT_FOUND(404, "Không tìm thấy người dùng"),
    AUTH_FAILED(401, "Email hoặc mật khẩu không chính xác"),
    ACCOUNT_LOCKED(403, "Tài khoản đã bị khóa"),
    NOT_NULL(400, "Không được để trống"),
    INVALID_SIZE(400, "Độ dài ký tự không hợp lệ"),
    INVALID_MIN(400, "Giá trị đầu vào không hợp lệ"),
    INVALID_PHONE(400, "Định dạng số điện thoại không hợp lệ"),
    INVALID_EMAIL(400, "Định dạng email không hợp lệ"),
    INVALID_PASSWORD(400, "Mật khẩu cũ không chính xác"),
    INVALID_TOKEN(401, "Token không hợp lệ hoặc đã hết hạn"),
    INVALID_ROLE(400, "Vai trò không hợp lệ"),
    UNAUTHORIZED(403, "Không có quyền"),
    COMPANY_NOT_FOUND(404, "Không tìm thấy công ty"),
    COMPANY_TAX_CODE_EXISTED(400, "Mã số thuế đã tồn tại"),
    USER_ALREADY_HAS_COMPANY(400, "Người dùng đã thuộc một công ty"),
    EMPLOYER_NO_COMPANY(400, "Nhà tuyển dụng chưa liên kết với công ty nào"),
    CATEGORY_NOT_FOUND(404, "Không tìm thấy danh mục"),
    CATEGORY_EXISTED(400, "Danh mục đã tồn tại"),
    CATEGORY_IN_USE(400, "Danh mục đang được sử dụng bởi tin tuyển dụng"),
    JOB_NOT_FOUND(404, "Không tìm thấy tin tuyển dụng"),
    APPLICATION_NOT_FOUND(404, "Không tìm thấy đơn ứng tuyển"),
    ALREADY_APPLIED(400, "Bạn đã ứng tuyển công việc này rồi"),
    CANNOT_WITHDRAW_APPLICATION(400, "Chỉ có thể rút đơn ứng tuyển khi đang ở trạng thái chờ duyệt");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
