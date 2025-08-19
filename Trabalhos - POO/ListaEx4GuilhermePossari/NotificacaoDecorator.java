public abstract class NotificacaoDecorator implements Notificacao {
	private Notificacao notificacao;

	public NotificacaoDecorator(Notificacao notificacao){
		this.notificacao = notificacao;
	}

	public abstract void enviarNotificacao(String mensagem);

	public Notificacao getNotificacao(){
		return this.notificacao;
	}


}
