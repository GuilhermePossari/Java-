public class NotificacaoBasica implements Notificacao {

	public NotificacaoBasica(){

	}


	@Override
	public void enviarNotificacao(String mensagem){
		System.out.println(mensagem);
	}
	

}
