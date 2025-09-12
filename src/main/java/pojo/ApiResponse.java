package pojo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
//@AllArgsConstructor
public class ApiResponse<T> {
	
    private boolean success;
    private String message;
    private int codigo;
    private T data;

	public ApiResponse(boolean success, String message, int codigo, T data) {
		this.success = success;
		this.message = message;
		this.codigo = codigo;
		this.data = data;
	}
    
    public static <T> ApiResponse<T> success(T data, int codigo, String message) {
        return new ApiResponse<>(true, message, codigo, data);
    }

    public static <T> ApiResponse<T> error(String message, int codigo) {
        return new ApiResponse<>(false, message, codigo, null);
    }


	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public Object getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
    
}
