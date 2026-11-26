package me.kimmukwan.db.global;

public record ApiResponse<T>(
        int status,
        Boolean success,
        T data,
        Exception e
) {

    public static <T> ApiResponse<T> response(int status, Boolean success, T data, Exception e){
        return new ApiResponse<>(
                status,success,data,e
        );
    }
}
