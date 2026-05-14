public interface observable {

    public void notifyAllObservers();
    public void addObserver(observer observer);
    public void removeObserver(observer observer);
}
