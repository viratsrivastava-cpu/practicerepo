sap.ui.define([
    "sap/ui/thirdparty/jquery",
    "sap/ui/model/json/JSONModel"
], function (jQuery, JSONModel) {
    "use strict";

    return {
        callService: function (sURL, sMethod, oPayload) {
            return new Promise(function (resolve, reject) {
                switch (sMethod.toUpperCase()) {
                    case "GET":
                        jQuery.ajax({
                            url: sURL,
                            type: "GET",
                            success: function (data) {
                                resolve(data);
                            },
                            error: function (err) {
                                reject(err);
                            }
                        });
                        break;
                    case "POST":
                     
                        break;
                    default:
                        reject("Unsupported method");
                }
            });
        }
    };
});