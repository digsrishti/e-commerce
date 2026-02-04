package com.payment.controller;

import com.payment.model.PaymentResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
  public PaymentResponse makePayment(@RequestParam double amount)
  {
      if(amount>0)
      {
          return new PaymentResponse(true,"Payment successful");

      }
      else{
          return new PaymentResponse(false,"Invalid amount");
      }
  }




}
