module fr.btsciel.bindingobj_maurice {
    requires javafx.controls;
    requires javafx.fxml;


    opens fr.btsciel.bindingobj_maurice to javafx.fxml;
    exports fr.btsciel.bindingobj_maurice;
}