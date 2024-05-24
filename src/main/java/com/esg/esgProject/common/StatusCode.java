package com.esg.esgProject.common;

public class StatusCode {

    /* 성공 */
    public static final String OK = "200";

    /* 잘못된 요청 */
    public static final String BAD_REQUEST = "400";

    /* 인증되지 않은 접근 */
    public static final String UNAUTHORIZED = "401";

    /* 권한이 없는 접근 */
    public static final String FORBIDDEN = "403";

    /* 서비스 오류 */
    public static final String ERROR_SERVICE = "410";

    /* 서버 오류 */
    public static final String INTERNAL_SERVER_ERROR = "500";

    /* 구현되지 않은 기능 요청 */
    public static final String NOT_IMPLEMENTED = "501";

    /* 서버 게이트웨이 오류  */
    public static final String BAD_GATEWAY = "502";

}
