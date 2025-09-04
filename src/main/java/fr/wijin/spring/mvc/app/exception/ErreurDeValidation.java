package fr.wijin.spring.mvc.app.exception;

import java.util.List;

public class ErreurDeValidation extends RuntimeException {
    
    private List<String> list;

    public ErreurDeValidation(String message, List<String> list) {
        super(message);
        this.list = list;
    }

    public List<String> getList() {
        return list;
    }

    public void setList(List<String> list) {
        this.list = list;
    }

    
}
