package example.message_converters_withlifecycle;

public class MessageConverter {

	IMessageConverter converter;
	String message;
	public MessageConverter() {
		super();
		System.out.println("Message Converter object created");
	}
	
	public void convert(String message)
	{
		String result = converter.convertTo(message);
		System.out.println(result);
	}

	public IMessageConverter getConverter() {
		return converter;
	}

	public void setConverter(IMessageConverter converter) {
		this.converter = converter;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	public void init()
	{
		System.out.println("Init method called");
	}
	
	public void destroy()
	{
		System.out.println("Destruction method called");
		converter = null;
		message =null;
	}

	@Override
	public String toString() {
		return "MessageConverter [converter=" + converter + ", message=" + message + "]";
	}
	
	
}
