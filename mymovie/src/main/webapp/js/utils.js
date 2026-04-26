var baseUrl = 'http://localhost:8080';

function ajax(options) {
    var defaults = {
        url: '',
        method: 'POST',
        data: {},
        success: function() {},
        error: function() {}
    };
    
    var opts = $.extend({}, defaults, options);
    
    $.post(baseUrl + opts.url, opts.data, function(response) {
        if (response.code === 200) {
            opts.success(response);
        } else {
            opts.error(response);
        }
    }, 'json').fail(function(xhr, status, error) {
        opts.error({ code: xhr.status, message: '请求失败: ' + error });
    });
}

function getCookie(name) {
    var arr = document.cookie.match(new RegExp('(^| )' + name + '=([^;]*)(;|$)'));
    if (arr != null) return decodeURIComponent(arr[2]);
    return null;
}

function setCookie(name, value, days) {
    var exp = new Date();
    exp.setTime(exp.getTime() + days * 24 * 60 * 60 * 1000);
    document.cookie = name + '=' + encodeURIComponent(value) + ';expires=' + exp.toGMTString() + ';path=/';
}

function removeCookie(name) {
    setCookie(name, '', -1);
}

function showAlert(message, type) {
    var alertType = type || 'success';
    var alertClass = 'alert-success';
    if (alertType === 'error') {
        alertClass = 'alert-danger';
    } else if (alertType === 'warning') {
        alertClass = 'alert-warning';
    }
    
    var alertDiv = document.createElement('div');
    alertDiv.className = 'alert ' + alertClass;
    alertDiv.innerHTML = message;
    alertDiv.style.position = 'fixed';
    alertDiv.style.top = '20px';
    alertDiv.style.left = '50%';
    alertDiv.style.transform = 'translateX(-50%)';
    alertDiv.style.zIndex = '9999';
    alertDiv.style.minWidth = '300px';
    
    document.body.appendChild(alertDiv);
    
    setTimeout(function() {
        alertDiv.remove();
    }, 3000);
}

function formatDate(dateStr) {
    if (!dateStr) return '';
    var date = new Date(dateStr);
    var year = date.getFullYear();
    var month = (date.getMonth() + 1).toString().padStart(2, '0');
    var day = date.getDate().toString().padStart(2, '0');
    return year + '-' + month + '-' + day;
}

function formatMoney(money) {
    if (!money) return '0.00';
    return parseFloat(money).toLocaleString('zh-CN', {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });
}

function checkLogin() {
    var user = getCookie('user');
    if (!user) {
        window.location.href = 'login.html';
        return false;
    }
    return JSON.parse(user);
}

function logout() {
    removeCookie('user');
    window.location.href = 'login.html';
}

function generateId() {
    return Date.now() + Math.random().toString(36).substr(2, 9);
}
