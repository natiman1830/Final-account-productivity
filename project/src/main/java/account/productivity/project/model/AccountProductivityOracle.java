package account.productivity.project.model;

import java.util.Date;

public class AccountProductivityOracle {

    String acctName;
    String acctNumber;
    String solID;
    String branchName;
    String districtID;
    String distName;
    String acctStatus;
    String schemeType;
    String acctBalance;
    Date acctOpenDate;
    Date lastTranDate;
    String schemCode;
    String frezReason;
    String frezCode;

    public String getAcctName() {
        return acctName;
    }

    public void setAcctName(String acctName) {
        this.acctName = acctName;
    }

    public String getAcctNumber() {
        return acctNumber;
    }

    public void setAcctNumber(String acctNumber) {
        this.acctNumber = acctNumber;
    }

    public String getSolID() {
        return solID;
    }

    public void setSolID(String solID) {
        this.solID = solID;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getDistrictID() {
        return districtID;
    }

    public void setDistrictID(String districtID) {
        this.districtID = districtID;
    }

    public String getDistName() {
        return distName;
    }

    public void setDistName(String distName) {
        this.distName = distName;
    }

    public String getAcctStatus() {
        return acctStatus;
    }

    public void setAcctStatus(String acctStatus) {
        this.acctStatus = acctStatus;
    }

    public String getSchemeType() {
        return schemeType;
    }

    public void setSchemeType(String schemeType) {
        this.schemeType = schemeType;
    }

    public String getAcctBalance() {
        return acctBalance;
    }

    public void setAcctBalance(String acctBalance) {
        this.acctBalance = acctBalance;
    }

    public Date getAcctOpenDate() {
        return acctOpenDate;
    }

    public void setAcctOpenDate(Date acctOpenDate) {
        this.acctOpenDate = acctOpenDate;
    }

    public Date getLastTranDate() {
        return lastTranDate;
    }

    public void setLastTranDate(Date lastTranDate) {
        this.lastTranDate = lastTranDate;
    }

    public String getSchemCode() {
        return schemCode;
    }

    public void setSchemCode(String schemCode) {
        this.schemCode = schemCode;
    }

    public String getFrezReason() {
        return frezReason;
    }

    public void setFrezReason(String frezReason) {
        this.frezReason = frezReason;
    }

    public String getFrezCode() {
        return frezCode;
    }

    public void setFrezCode(String frezCode) {
        this.frezCode = frezCode;
    }

    public AccountProductivityOracle(String acctName, String acctNumber, String solID, String branchName, String districtID, String distName, String acctStatus, String schemeType, String schemCode, String frezReason, String frezCode, String acctBalance, Date acctOpenDate, Date lastTranDate) {
        this.acctName = acctName;
        this.acctNumber = acctNumber;
        this.solID = solID;
        this.branchName = branchName;
        this.districtID = districtID;
        this.distName = distName;
        this.acctStatus = acctStatus;
        this.schemeType = schemeType;
        this.schemCode = schemCode;
        this.frezReason = frezReason;
        this.frezCode = frezCode;
        this.acctBalance = acctBalance;
        this.acctOpenDate = acctOpenDate;
        this.lastTranDate = lastTranDate;
    }
}