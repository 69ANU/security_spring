package restful_web_services;


import java.time.LocalDateTime;

public class ErrorDetails {
	private LocalDateTime timestamp; //timestamp
	private String message;//message
	private String details;//details
	public ErrorDetails(LocalDateTime timestamp, String message, String details) {
		super();
		this.timestamp = timestamp;
		this.message = message;
		this.details = details;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public String getMessage() {
		return message;
	}
	public String getDetails() {
		return details;
	}
	
	
	

}
