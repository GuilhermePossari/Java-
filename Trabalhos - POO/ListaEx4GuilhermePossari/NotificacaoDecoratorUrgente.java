public class NotificacaoDecoratorUrgente extends NotificacaoDecorator {
	
	public NotificacaoDecoratorUrgente(Notificacao notificacao){
		super(notificacao);
	}

	@Override
	public void enviarNotificacao(String mensagem){
		getNotificacao().enviarNotificacao(this.deixarUrgente(mensagem));	
	}

	private String deixarUrgente(String mensagem){
		return "URGENTE: " + mensagem;
	} 
}
