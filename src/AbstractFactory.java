interface button{
    public void click();
}
interface checkbox{
    public void check();
}
class Windowsbutton implements button{
    public void click(){
        System.out.println("windows button  clicked");
    }
}
class Macbutton implements button{
    public void click(){
        System.out.println("mac button clicked");
    }
}
class Windowscheckbox implements checkbox{
    public void check(){
        System.out.println("check window checkbox");
    }
}
class Maccheckbox implements checkbox{
    public void check(){
        System.out.println("check Mac checkbox");
    }
}
interface Factory1{
    public button createbutton();
    public checkbox createcheckbox();
}
class WindowsFactory implements Factory1{
    public button createbutton(){
        return new Windowsbutton();
    }
    public checkbox createcheckbox(){
        return new Windowscheckbox();
    }
}class MacFactory implements Factory1{

    public button createbutton(){
        return new Macbutton();
    }
    public checkbox createcheckbox(){
        return new Maccheckbox();
    }
}
interface PaymentProcessor{
    public void payment();
}
interface RefundProcessor{
    public void refund();
}
class StripePaymentProcessor implements PaymentProcessor{
    public void payment(){
        System.out.println("paid using stripe");
    }
}class StripeRefundProcessor implements RefundProcessor{
    public void refund(){
        System.out.println("refund using stripe");
    }
}
class PaypalPaymentProcessor implements PaymentProcessor{
    public void payment(){
        System.out.println("paid using paypal");
    }
}class PaypalRefundProcessor implements RefundProcessor{
    public void refund(){
        System.out.println("refund using paypal");
    }
}
interface Factory2{
    public PaymentProcessor paymentProcessor();
    public RefundProcessor refundProcessor();
}
class StripeFactory implements Factory2{
    public PaymentProcessor paymentProcessor(){
        return new StripePaymentProcessor();
    }
    public RefundProcessor refundProcessor(){
        return new StripeRefundProcessor();
    }
}
class PaypalFactory implements Factory2{
    public PaymentProcessor paymentProcessor(){
        return new PaypalPaymentProcessor();
    }
    public RefundProcessor refundProcessor(){
        return new PaypalRefundProcessor();
    }
}






















public class AbstractFactory {
    public static void main(String[] args) {
//        Factory1 factory1=new WindowsFactory();
//        Factory1 factory2=new MacFactory();
//        factory1.createbutton().click();
//        factory2.createbutton().click();

        Factory2 factory2=new StripeFactory();
        factory2.paymentProcessor().payment();
        Factory2 factory3=new PaypalFactory();
        factory3.paymentProcessor().payment();

    }
}
