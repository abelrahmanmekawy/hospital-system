package pattern;

public interface SystemObserver {

    void onDataChanged(String changeType, Object changedObject);

    void onLoadingStarted(String taskName);

    void onLoadingFinished(String taskName);
}