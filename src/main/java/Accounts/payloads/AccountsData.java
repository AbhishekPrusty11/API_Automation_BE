package Accounts.payloads;

import Accounts.pojos.request.accCreationReq;

public class AccountsData {

	public static accCreationReq primaryaccount() {
		accCreationReq primacc = new accCreationReq();
		primacc.setAccountType("savings");
		primacc.setNickname("Primary Account");
		primacc.setOpeningBalance(10000);

		return primacc;

	}
	public static accCreationReq secondaryaccount() {
		accCreationReq primacc = new accCreationReq();
		primacc.setAccountType("savings");
		primacc.setNickname("Secondary Account");
		primacc.setOpeningBalance(5000);

		return primacc;

	}
	public static Accounts.pojos.request.renameSecAcc renameSecAcc() {
		Accounts.pojos.request.renameSecAcc rensecacc=new Accounts.pojos.request.renameSecAcc();
		rensecacc.setNickname("New Updated Secondary Account");
		return rensecacc;
	}
}
