package com.apiautomation.pojo;

import java.util.List;

public class courses {
    private List<webAutomation> webAutomation;
    private List<api> api;
    private List<mobile> mobile;
    public List<com.apiautomation.pojo.webAutomation> getWebAutomation() {
        return webAutomation;
    }
    public void setWebAutomation(List<com.apiautomation.pojo.webAutomation> webAutomation) {
        this.webAutomation = webAutomation;
    }
    public List<com.apiautomation.pojo.api> getApi() {
        return api;
    }
    public void setApi(List<com.apiautomation.pojo.api> api) {
        this.api = api;
    }
    public List<com.apiautomation.pojo.mobile> getMobile() {
        return mobile;
    }
    public void setMobile(List<com.apiautomation.pojo.mobile> mobile) {
        this.mobile = mobile;
    }
}
