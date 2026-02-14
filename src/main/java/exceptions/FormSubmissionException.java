package exceptions;

public class FormSubmissionException extends RuntimeException{

	public FormSubmissionException(String message) {
		super(message);
	}
	
	public FormSubmissionException(String message, Throwable cause) {
		super(message,cause);
	}
}
