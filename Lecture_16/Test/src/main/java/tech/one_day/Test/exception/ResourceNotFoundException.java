package tech.one_day.Test.exception;

public class ResourceNotFoundException  extends  RuntimeException{
    public ResourceNotFoundException(String msg){
        super(msg);
    }
}
