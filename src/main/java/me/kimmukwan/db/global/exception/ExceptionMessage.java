package me.kimmukwan.db.global.exception;

public enum ExceptionMessage {

    NOT_INFO("값을 확인해 주세요"),
    EQUAL_USER("존재하는 닉네임 입니다"),
    NOT_FOUND_USER("존재하지 않는 유저입니다"),
    NOT_EQUAL_PASSWORD("비밀번호가 일치하지 않습니다"),
    NOT_EQUAL_REFRESHTOKEN("유효하지 않은 토큰이거나 말료되었습니다");


    private final String description;

    ExceptionMessage(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
