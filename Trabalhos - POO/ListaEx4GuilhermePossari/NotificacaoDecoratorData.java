import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NotificacaoDecoratorData extends NotificacaoDecorator{
	
	public NotificacaoDecoratorData(Notificacao notificacao){
		super(notificacao);
	}

	@Override
	public void enviarNotificacao(String mensagem){
		getNotificacao().enviarNotificacao(deixarData(mensagem));
	}

	public String deixarData(String mensagem){
		LocalDateTime data = LocalDateTime.now();
		DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

		return mensagem + " que foi modificado em " + data.format(formatador);
	}
}
