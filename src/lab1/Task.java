package lab1;

public class Task {
    
    private String name;
    private boolean isComplete;
    
    public Task(String name){
        this.name = name;
        this.isComplete = false;
    }
    
    public String getName(){
        return name;
    }
    
    public boolean getIsComplete(){
        return isComplete;
    }
    
    public void setIsComplete(boolean isTaskChecked){
        this.isComplete = isTaskChecked;
    }
    
    @Override
    public String toString(){
        return name + (isComplete ? "(Completada)" : " " );
    }
}
