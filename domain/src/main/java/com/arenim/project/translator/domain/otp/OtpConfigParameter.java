package com.arenim.project.translator.domain.otp;

public class OtpConfigParameter {
    private Integer length = 8;
    private String algorithm = "HmacSha1";
    private Integer windowSize = 10;

    public Integer getLength() {
        return length;
    }

    public OtpConfigParameter withLength(Integer length) {
        this.length = length;
        return this;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public OtpConfigParameter withAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public Integer getWindowSize() {
        return windowSize;
    }

    public OtpConfigParameter withWindowSize(Integer windowSize) {
        this.windowSize = windowSize;
        return this;
    }
}
