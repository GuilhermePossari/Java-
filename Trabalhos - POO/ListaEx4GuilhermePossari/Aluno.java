public class Aluno implements Observer{
	private String nome;
	private Notificacao noti;

	public Aluno(String nome, Notificacao noti){
		this.nome = nome;
		this.noti = noti;
	}

	public String getNome(){
		return nome;
	}

	public void setNotificacao(Notificacao notiNova){
		this.noti = notiNova;
	}

	@Override
	public void Update(){
		noti.enviarNotificacao("O aluno " + nome + " foi notificado");
	}

	@Override
	public String toString(){
		return nome;
	}
}
