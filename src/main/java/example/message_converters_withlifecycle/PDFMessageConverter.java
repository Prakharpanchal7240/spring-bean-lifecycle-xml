package example.message_converters_withlifecycle;

public class PDFMessageConverter implements IMessageConverter {

	public String convertTo(String message) {
		
		return "<pdf>" + message + "</pdf>";
	}

}
