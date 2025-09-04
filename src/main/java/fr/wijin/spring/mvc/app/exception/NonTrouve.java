package fr.wijin.spring.mvc.app.exception;

public class NonTrouve extends Exception {
    
    private final Object key;

    public NonTrouve(String type, Object key){
        super("Non trouvé [" + type + "]");
        this.key = key;
    }

    public Object getKey(){
        return key;
    }
}
