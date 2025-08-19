public class NotificacaoDecoratorMaiusculo extends NotificacaoDecorator {
	
	public NotificacaoDecoratorMaiusculo(Notificacao notificacao){
		super(notificacao);
	}

	@Override
	public void enviarNotificacao(String mensagem){
		getNotificacao().enviarNotificacao(deixarMaiusculo(mensagem));
	}

	public String deixarMaiusculo(String mensagem){
		return mensagem.toUpperCase();
	}
}
