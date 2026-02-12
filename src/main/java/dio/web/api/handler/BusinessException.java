package dio.web.api.handler;

public class BusinessException extends RuntimeException{

    public BusinessException(String mesagem){
        super(mesagem);
    }
    public BusinessException(String mesagem, Object ... params) {
        super(String.format(mesagem, params));
    }

}
