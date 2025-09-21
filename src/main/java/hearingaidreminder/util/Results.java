package hearingaidreminder.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Results implements Serializable {
    private Integer code;
    private String message;
    private Object data;


    public static Results ok(Object data){
        return new Results(200,"ok",data);
    }

    public static Results fail(Integer code,String message,Object data){
        return new Results(code,message,data);
    }

    public static Results fail(String message){
        return  new Results(400,message,null);
    }
    public static Results success(String message,Object data){
        return new Results(200,message,data);
    }

    public static Results success(String message){
        return new Results(200,message,null);
    }
}