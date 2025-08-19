public interface Subject {
	void Attach(Observer obs);

	void Detach(Observer obs);

	void Notify();

	void setSubject();
}
