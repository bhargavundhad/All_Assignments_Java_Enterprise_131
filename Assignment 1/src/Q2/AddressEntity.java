/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Q2;

/**
 *
 * @author root
 */
public class AddressEntity {
    private String name;
    private String homeAddress;
    private String homePhone;
    private String businessAdderss;
    private String businessPhone;
    private String fax;
    private String cell;
    private String pager;

    public AddressEntity(String name, String homeAddress, String homePhone, String businessAdderss, String businessPhone, String fax, String cell, String pager) {
        this.name = name;
        this.homeAddress = homeAddress;
        this.homePhone = homePhone;
        this.businessAdderss = businessAdderss;
        this.businessPhone = businessPhone;
        this.fax = fax;
        this.cell = cell;
        this.pager = pager;
    }

    public String getName() {
        return name;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public String getHomePhone() {
        return homePhone;
    }

    public String getBusinessAdderss() {
        return businessAdderss;
    }

    public String getBusinessPhone() {
        return businessPhone;
    }

    public String getFax() {
        return fax;
    }

    public String getCell() {
        return cell;
    }

    public String getPager() {
        return pager;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public void setHomePhone(String homePhone) {
        this.homePhone = homePhone;
    }

    public void setBusinessAdderss(String businessAdderss) {
        this.businessAdderss = businessAdderss;
    }

    public void setBusinessPhone(String businessPhone) {
        this.businessPhone = businessPhone;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public void setPager(String pager) {
        this.pager = pager;
    }
    
    
}
