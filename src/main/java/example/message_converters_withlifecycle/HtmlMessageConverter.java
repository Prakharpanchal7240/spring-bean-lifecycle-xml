package example.message_converters_withlifecycle;

public class HtmlMessageConverter implements IMessageConverter {

	public HtmlMessageConverter() {
		super();
	}



	@Override
	public String convertTo(String message) {
		return "<html>"+ message+" </html>";
	}
}
