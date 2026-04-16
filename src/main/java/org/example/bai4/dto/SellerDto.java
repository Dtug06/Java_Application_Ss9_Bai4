

package org.example.bai4.dto;

public class SellerDto {
    // Bước 1: Thông tin cá nhân
    private String fullName;
    private String phone;
    private String email;
    private String identityNumber;

    // Bước 2: Thông tin Gian hàng
    private String shopName;
    private String shopAddress;
    private String taxCode;
    private String bankAccount;


    public SellerDto(String fullName, String phone, String email, String identityNumber, String shopName, String shopAddress, String taxCode, String bankAccount) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.identityNumber = identityNumber;
        this.shopName = shopName;
        this.shopAddress = shopAddress;
        this.taxCode = taxCode;
        this.bankAccount = bankAccount;
    }

    public SellerDto() {

    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdentityNumber() {
        return identityNumber;
    }

    public void setIdentityNumber(String identityNumber) {
        this.identityNumber = identityNumber;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(String bankAccount) {
        this.bankAccount = bankAccount;
    }
}