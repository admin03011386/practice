package user2.practice.pojo;


public class Result {
    private Integer code;
    private String message;
    private Object data;

    public Result() {}

    public Result(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static Result success(Object data){
        Result result = success();
        result.data=data;
        return result;
    }

    public static Result success(){
        Result result = new Result();
        result.code=200;
        result.message="success";
        return result;
    }

    public static Result error(String message){
        Result result = new Result();
        result.code=400;
        result.message=message;
        return result;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
