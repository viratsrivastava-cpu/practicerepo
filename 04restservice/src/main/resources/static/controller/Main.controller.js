sap.ui.define([
    "sap/ui/core/mvc/Controller",
    "sap/ui/model/json/JSONModel"
], function (Controller, JSONModel) {
    "use strict";

    return Controller.extend("com.virat.controller.Main", {
		onLoadData: function () {
		    var that = this;

		    jQuery.ajax({
		        url: "/vendor",        
		        type: "GET",
		        dataType: "json",
		        success: function (data) {
		            var oTable = that.getView().byId("idTable");
		            var oModel = new JSONModel();

		            
		            oModel.setData(data);            
		            that.getView().setModel(oModel);
		            oTable.bindRows("/");
		        },
		        error: function (err) {
		            console.error("Error fetching data:", err);
		            sap.m.MessageToast.show("Failed to load vendor data.");
		        }
		    });
		}
        });
});