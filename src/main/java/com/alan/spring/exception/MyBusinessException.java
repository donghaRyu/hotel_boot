package com.alan.spring.exception;

public class MyBusinessException extends Exception {
    /**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private final int code;
    public MyBusinessException(int code) {
        super();
        this.code = code;
    }
    public MyBusinessException(String message, Throwable cause, int code) {
        super(message, cause);
        this.code = code;
    }
    public MyBusinessException(String message, int code) {
        super(message);
        this.code = code;
    }
    public MyBusinessException(Throwable cause, int code) {
        super(cause);
        this.code = code;
    }
    public int getCode() {
        return this.code;
    }
}