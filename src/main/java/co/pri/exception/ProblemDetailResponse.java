package co.pri.exception;

/**
 * Problem-detail-style error body returned by the global exception handler.
 *
 * @param title  short error category
 * @param detail human-readable explanation
 * @param status HTTP status code
 */
public record ProblemDetailResponse(String title, String detail, int status) {}
