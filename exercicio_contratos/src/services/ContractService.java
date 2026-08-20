package services;

import java.time.LocalDate;

import entities.Contract;

public class ContractService {

	private OnlinePaymentService onlinePaymentService;
	
	public ContractService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}

	public void processContract(Contract contract, int parcelas) {
		
		double basicQuota = contract.getTotalValue() / parcelas;
		
		for (int i = 1; i <= parcelas; i++) {
			LocalDate dueDate = contract.getDate().plusMonths(i);
			
			double interest = onlinePaymentService.interest(basicQuota, i);
			double fee = onlinePaymentService.paymentFee(basicQuota + interest);
			double quota = basicQuota + interest + fee;
			
			contract.getInstallments().add(new entities.Installment(dueDate, quota));
		}
		
	}
	

}
