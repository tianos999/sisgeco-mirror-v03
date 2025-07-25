var procesoAbrir;
var procesoTemporal;
var idArea;
var idCompSiguiente;
var relojMostrarUsuario;
var P_IGV = 98;
var P_RED = 95;
var P_TOT = 999999998;
var P_TOT_SIMU = 999999999;
var P_DIF = 999999999;

function compareDetalleRecibo_Fac(d, c) {
	var b = d.numServicio;
	var a = c.numServicio;
	if (d.imponible === false) {
		b = b * 1000;
		if (d.numServicio == P_IGV || d.numServicio == P_RED) {
			b = b * 1000
		}
	}
	if (c.imponible === false) {
		a = a * 1000;
		if (c.numServicio == P_IGV || c.numServicio == P_RED) {
			a = a * 1000
		}
	}
	return b - a
}

function cargaDataListAuto(j, c, g, f, d, b) {
	var h = j;
	var a;
	saltoSiguienteDataList(g, f);
	for (var e in h) {
		a += "<option>" + h[e].descripcion + "</option>"
	}
	$(c).html(a);
	$(g).keypress(function(k) {
		var i = k.charCode || k.keyCode;
		if (i == 27) {
			$(g).val("")
		} else {
			i = k.keyCode;
			if (i == 115) {} else {
				if (i == 113) {
					if ((d === undefined || d === null)) {
						return
					}
					if (d != null) {
						getDataOT(d, function() {
							$(g).unbind();
							$(g).addClass("autocompleteBuscando")
						}, function(m) {
							cargaDataListAuto(m, c, g, f, d)
						}, function(m) {
							$(g).removeClass("autocompleteBuscando");
							if (m !== true) {
								cargaDataListAuto(j, c, g, f, d)
							}
							$(g).focus()
						})
					}
				}
			}
		}
		var l = false;
		$(g).blur(function() {
			for (var m in h) {
				if (h[m].descripcion == $.trim($(g).val())) {
					l = true
				}
			}
			if (!l) {
				$(g).val("")
			}
		});
		if (b != null) {
			b()
		}
	})
}

function cargaDataAutoComp(t, p, a, d, f, k, h, e, r, g, l) {
	if (t === undefined || t === null || t === "") {
		return
	}
	var q = [];
	saltoSiguiente(p, d);
	var o = false;
	var s = (k === null) ? 0 : k;
	var c;
	for (var n in t) {
		if (t[n].id === "-1") {
			o = true
		}
		var m = {};
		var j = $.trim(t[n].id);
		var b = t[n].descripcion;
		m.value = j;
		m.label = j + " | " + decodificaHtml(b);
		if (r !== undefined && r !== null && r === true) {
			m.label = j + " | " + decodificaHtml(b);
			m.otroCampo = t[n].otroCampo
		}
		q[n] = m
	}
	$(p).autocomplete("destroy");
	if (g !== undefined && g !== null && g === true) {
		$(a).addClass("autocompcasesensitive")
	} else {
		$(a).addClass("autocomp")
	}
	$(p).addClass("autocomp");
	$(p).autocomplete({
		source: q,
		selectFirst: true,
		autoFocus: false,
		delay: 0,
		minLength: s,
		select: function(i, u) {
			$(p).val($.trim((u.item.label).split(" | ")[0]));
			$(a).val((u.item.label).split(" | ")[1]);
			if (f !== undefined && f !== null && f !== "") {
				if (r !== undefined && r !== null && r === true) {
					f($.trim($.trim((u.item.label).split(" | ")[0])), $.trim($.trim((u.item.otroCampo))))
				} else {
					f($.trim($.trim((u.item.label).split(" | ")[0])))
				}
			}
			if (!$.browser.mozilla) {
				$(d).focus()
			}
		},
		search: function(i, u) {
			$(a).val("")
		}
	});
	$(p).autocomplete("flushCache");
	$(p).focus(function() {
		this.select()
	});
	$(p).blur(function() {
		if ($(a).val().length == "0" || $(p).val().length == "0") {
			$(a).val("");
			$(p).val("")
		}
	});
	$(d).keypress(function(u) {
		var i = u.which || u.keyCode;
		if (u.shiftKey && i == 9) {
			$(d).val($.trim($(d).val()));
			$(d).blur();
			$(p).focus();
			return false
		}
		return true
	});
	$(p).keypress(function(u) {
		var i = u.charCode || u.keyCode;
		if (i == 13) {
			if ($(a).val().length == "0" || $(p).val().length == "0") {
				$(a).val("");
				$(p).val("")
			}
			$(d).focus()
		} else {
			if (i == 27) {
				$(a).val("")
			} else {
				if (i >= 48 && i <= 57) {
					if ($(p).val().length + 1 >= s) {
						$(p).autocomplete("search", $(p).val() + String.fromCharCode(i))
					}
				} else {
					i = u.keyCode;
					if (i == 113) {
						var v = "";
						$(p).autocomplete({
							minLength: 0
						});
						$(p).autocomplete("search", v);
						$(p).autocomplete({
							minLength: k
						})
					} else {
						if (i == 115) {
							if ((h === undefined || h === null) && (e === undefined || e === null)) {
								return
							}
							if (h != null) {
								if ($(l).val() === undefined || $(l).val() === null || $(l).val() === "true") {
									getDataOT(h, function() {
										estilosInicioBusquedaAC(p, a)
									}, function(w) {
										if (o === true) {
											agregaItemTodos(w)
										}
										cargaDataAutoComp(w, p, a, d, f, k, h, null, null, null, l)
									}, function(w) {
										estilosFinBusquedaAC(p, a);
										if (w !== true) {
											cargaDataAutoComp(t, p, a, d, f, k, h, null, null, null, l)
										}
										$(p).focus()
									})
								}
							} else {
								if (e != null) {
									estilosInicioBusquedaAC(p, a);
									e();
									estilosFinBusquedaAC(p, a)
								}
							}
						}
					}
				}
			}
		}
	})
}

function crearDialog(a) {
	$(a.div).dialog({
		closeOnEscape: (a.escape !== undefined && a.escape !== null) ? a.escape : false,
		autoOpen: false,
		height: a.alto,
		width: a.ancho,
		resizable: false,
		modal: true,
		title: a.titulo,
		open: function() {
			if (a.mostrarBotonClose !== undefined && a.mostrarBotonClose !== null && a.mostrarBotonClose == true) {
				$(".ui-dialog-titlebar-close").show()
			} else {
				$(".ui-dialog-titlebar-close").hide()
			}
			if (a.funcionOpen !== null & a.funcionOpen !== "") {
				a.funcionOpen()
			} else {
				$(a.div).html(a.contenido)
			}
		},
		close: function() {
			if (a.funcionClose !== null && a.funcionClose !== undefined && a.funcionClose !== "") {
				a.funcionClose()
			}
		},
		buttons: a.botones
	})
}

function sortById(b, a) {
	return b.id - a.id
}

function sortByArticulo(b, a) {
	return b.articulo - a.articulo
}

function sortByDesc(b, a) {
	return b.descripcion > a.descripcion
}

function estilosInicioBusquedaAC(a, b) {
	$(a).autocomplete("destroy");
	$(a).val("");
	$(b).val("");
	adco(a, true);
	$(b).removeClass("lbFracaso");
	$(a).focus();
	$(a).addClass("autocompleteBuscando");
	adco(a, false);
	$(a).unbind()
}

function estilosFinBusquedaAC(a, b) {
	$(a).removeClass("autocompleteBuscando");
	adco(a, true)
}

function getDataOT(d, e, c, b) {
	var a = false;
	ajaxGeneral("obtenerListaOT.htm", {
		idTablaTipo: d
	}, function() {
		e()
	}, function(f) {
		ejecutarSuccessDefault(f, function(g, i) {
			i = i.replace(/\x60/g, "\xb4");
			var h = JSON.parse(i);
			c(h);
			a = true
		}, function(g) {
			console.log(g)
		}, function(g) {
			console.log(g)
		}, true, true, true)
	}, function(h, f, g) {
		console.log(g)
	}, function() {
		b(a)
	}, false, true)
}

function cargaDataAutoCompConTipo(s, n, b, f, d, h, g, e, k, o) {
	saltoSiguiente(n, d);
	var r = (h === null) ? 0 : h;
	var p = [];
	for (var m in s) {
		var l = {};
		var j = $.trim(s[m].id);
		var c = $.trim(s[m].descripcion);
		var q = $.trim(s[m].idTipo);
		var a = $.trim(s[m].tipo);
		l.value = j;
		l.idTipo = q;
		l.label = j + " | " + a + " | " + decodificaHtml(c);
		p[m] = l
	}
	$(n).autocomplete("destroy");
	$(b).addClass("autocomp");
	$(o).addClass("autocomp");
	$(f).addClass("autocomp");
	$(n).addClass("autocomp");
	$(n).autocomplete({
		source: p,
		selectFirst: true,
		autoFocus: false,
		delay: 0,
		minLength: r,
		select: function(i, t) {
			$(b).val(t.item.value);
			$(n).val($.trim((t.item.label).split(" | ")[0]));
			$(f).val($.trim((t.item.label).split(" | ")[1]));
			$(b).val((t.item.label).split(" | ")[2]);
			$(o).val(t.item.idTipo);
			if ($.browser.mozilla) {} else {
				$(d).focus()
			}
			if (k !== null && k !== undefined && k !== "") {
				k($.trim((t.item.label).split(" | ")[0]))
			}
		},
		search: function(i, t) {
			$(f).val("");
			$(b).val("")
		}
	});
	$(n).autocomplete("flushCache");
	$(n).focus(function() {
		this.select()
	});
	$(n).blur(function() {
		if ($(b).val().length == "0" || $(n).val().length == "0") {
			$(b).val("");
			$(n).val("");
			$(f).val("");
			$(o).val("")
		}
	});
	$(n).keypress(function(t) {
		var i = t.charCode || t.keyCode;
		if (i == 13) {
			if ($(b).val().length == "0" || $(n).val().length == "0") {
				$(b).val("");
				$(n).val("")
			}
			$(d).focus()
		} else {
			if (i == 27) {
				$(b).val("");
				$(n).val("")
			} else {
				if (i >= 48 && i <= 57) {
					if ($(n).val().length + 1 >= r) {
						$(n).autocomplete("search", $(n).val() + String.fromCharCode(i))
					}
				} else {
					i = t.keyCode;
					if (i == 113) {
						var u = "";
						$(n).autocomplete({
							minLength: 0
						});
						$(n).autocomplete("search", u);
						$(n).autocomplete({
							minLength: h
						})
					} else {
						if (i == 115) {
							if ((g === undefined || g === null) && (e === undefined || e === null)) {
								return
							}
							if (g != null) {
								getDataOT(g, function() {
									estilosInicioBusquedaAC(n, b)
								}, function(v) {
									cargaDataAutoCompConTipo(v, n, b, f, d, h, g, e, o)
								}, function(v) {
									estilosFinBusquedaAC(n, b);
									if (v !== true) {
										cargaDataAutoComp(s, n, b, f, d, h, g, e)
									}
									$(n).focus()
								})
							} else {
								if (e != null) {
									estilosInicioBusquedaAC(n, b);
									e();
									estilosFinBusquedaAC(n, b)
								}
							}
						}
					}
				}
			}
		}
	})
}

function buscarAC(a, c) {
	var b = "";
	if (c !== "") {
		var d = $(a).data("autocomplete").options.source;
		$.each(d, function(f, e) {
			if (c == e.value) {
				b = $.trim((e.label).split(" | ")[1]);
				return
			}
		})
	}
	return b
}

function obtenerDataAC(a) {
	var c = [];
	var b = $(a).data("autocomplete").options.source;
	$.each(b, function(e, d) {
		var g = d.value;
		var f = (d.label).split(" | ")[1];
		c.push({
			id: g,
			descripcion: f
		})
	});
	return c
}

function asignarDescripcionAutocompletablePorId(a, d) {
	var c = null;
	var b = $(a).data("autocomplete").options.source;
	$.each(b, function(f, e) {
		if (d.toString() == e.value) {
			c = $.trim((e.label).split(" | ")[1])
		}
	});
	return c
}

function asignarValorAC(c, a, f, h, d, e) {
	if (f !== null && f !== undefined && f !== "") {
		var b = 0;
		var g = $(c).data("autocomplete").options.source;
		$.each(g, function(j, i) {
			if (e) {
				var k = $.trim((i.label).split(" | ")[1]);
				if (f.toString() === k.toString()) {
					$(c).val(i.value);
					$(a).val(k);
					if (h !== undefined && h !== null) {
						if (d !== undefined && d !== null && d === true) {
							h($(c).val(), $.trim(i.otroCampo))
						} else {
							h($(c).val())
						}
					}
					b = 1;
					return
				}
			} else {
				$(c).val(f);
				if ($(c).val() == i.value) {
					$(a).val($.trim((i.label).split(" | ")[1]));
					if (h !== undefined && h !== null) {
						if (d !== undefined && d !== null && d === true) {
							h($(c).val(), $.trim(i.otroCampo))
						} else {
							h($(c).val())
						}
					}
					b = 1;
					return
				}
			}
		});
		if (b == 0) {
			$(c).val("");
			$(a).val("")
		}
	} else {
		$(c).val("");
		$(a).val("")
	}
}

function losttime(a) {
	var b = new Date().getTime();
	while ((new Date().getTime() - b) < a) {}
}

function asignarValorACConTipo(c, a, e, d) {
	if (d !== "") {
		var b = 0;
		$(c).val(d);
		var f = $(c).data("autocomplete").options.source;
		$.each(f, function(h, g) {
			if ($(c).val() == g.value || $.trim((g.label).split(" | ")[1]) == $.trim($(c).val())) {
				$(a).val($.trim((g.label).split(" | ")[2]));
				$(e).val($.trim((g.label).split(" | ")[1]));
				b = 1;
				return
			}
		});
		if (b === 0) {
			$(c).val("")
		}
	}
}

function autoSeleccionaProvinciaDistrito(c) {
	var a = (c.componentes == undefined || c.componentes == null) ? null : c.componentes;
	var b = (c.funcionDistrito == undefined || c.funcionDistrito == null) ? null : c.funcionDistrito(c.usuarioProvincia, a);
	var d;
	cargaDataAutoComp(c.listaProvincias, c.idCompProvincia, c.descCompProvincia, c.idCompDistrito, d = function(e) {
		if (!(c.funcionProvincia == undefined || c.funcionProvincia == null)) {
			c.funcionProvincia(e)
		}
		obtenerDistritos(e, c.usuarioDistrito, c.idCompDistrito, c.descCompDistrito, c.idCompSiguiente, (c.funcionDistrito == undefined || c.funcionDistrito == null) ? null : c.funcionDistrito(e, a), c.booTodos, null, c.funcionEnd !== null && c.funcionEnd !== undefined ? c.funcionEnd : null)
	}, 1, null, null);
	if (c.usuarioProvincia != 0 & c.usuarioDistrito != 0) {
		asignarValorAC(c.idCompProvincia, c.descCompProvincia, c.usuarioProvincia);
		obtenerDistritos(c.usuarioProvincia, c.usuarioDistrito, c.idCompDistrito, c.descCompDistrito, null, b, true, false);
		asignarValorAC(c.idCompDistrito, c.descCompDistrito, c.usuarioDistrito, b);
		$(c.idCompSiguiente).focus();
		if ((c.clickIguales != undefined || c.clickIguales != null) & c.clickIguales) {
			$(c.idCompSiguiente).click()
		}
		adco(c.idCompProvincia, false);
		adco(c.idCompDistrito, false)
	} else {
		if (c.usuarioProvincia != 0 & c.usuarioDistrito == 0) {
			asignarValorAC(c.idCompProvincia, c.descCompProvincia, c.usuarioProvincia, d);
			if (c.compAutoFoco == undefined && !c.compAutoFoco) {
				$(c.idCompDistrito).focus()
			} else {
				$(c.compAutoFoco).bind("click");
				$(c.idCompDistrito).unbind("click")
			}
			adco(c.idCompProvincia, false)
		} else {
			if (c.autoFoco == undefined) {
				$(c.idCompProvincia).focus()
			} else {
				$(c.compAutoFoco).focus()
			}
		}
	}
}

function autoSeleccionaProvinciaDistritoTodos(b) {
	var a = (b.funcionDistrito == undefined || b.funcionDistrito == null) ? null : b.funcionDistrito(b.usuarioProvincia);
	var c;
	cargaDataAutoComp(b.listaProvincias, b.idCompProvincia, b.descCompProvincia, b.idCompDistrito, c = function(d) {
		obtenerDistritosTodos(d, b.usuarioDistrito, b.idCompDistrito, b.descCompDistrito, b.idCompSiguiente, (b.funcionDistrito == undefined || b.funcionDistrito == null) ? null : b.funcionDistrito(d), false)
	}, 1, null, null);
	if (b.usuarioProvincia != 0 & b.usuarioDistrito != 0) {
		asignarValorAC(b.idCompProvincia, b.descCompProvincia, b.usuarioProvincia);
		obtenerDistritosTodos(b.usuarioProvincia, b.usuarioDistrito, b.idCompDistrito, b.descCompDistrito, null, a, true, false);
		asignarValorAC(b.idCompDistrito, b.descCompDistrito, b.usuarioDistrito, a);
		$(b.idCompSiguiente).focus();
		if ((b.clickIguales != undefined || b.clickIguales != null) & b.clickIguales) {
			$(b.idCompSiguiente).click()
		}
		adco(b.idCompProvincia, false);
		adco(b.idCompDistrito, false)
	} else {
		if (b.usuarioProvincia != 0 & b.usuarioDistrito == 0) {
			asignarValorAC(b.idCompProvincia, b.descCompProvincia, b.usuarioProvincia, c);
			if (b.compAutoFoco == undefined && !b.compAutoFoco) {
				$(b.idCompDistrito).focus()
			} else {
				$(b.compAutoFoco).bind("click");
				$(b.idCompDistrito).unbind("click")
			}
			adco(b.idCompProvincia, false)
		} else {
			if (b.autoFoco == undefined) {
				$(b.idCompProvincia).focus()
			} else {
				$(b.compAutoFoco).focus()
			}
		}
	}
}

function verificarCambiosAC(b, a, c) {
	$(b).keydown(function(e) {
		for (var d in a) {
			if (e.which == 8 || e.which >= 48 || e.which == 46) {
				$(a[d]).val("")
			}
		}
		if (c !== undefined && c !== null) {
			c(a)
		}
	})
}

function cerrarPestania() {
	var a = $(".ui-tabs-selected").children();
	$(a[1]).click();
	gotoHead()
}

function redondea(a, c) {
	var d = parseFloat(a);
	var b = "0.00";
	if (!isNaN(d)) {
		d = Math.round(d * Math.pow(10, c)) / Math.pow(10, c);
		b = String(d);
		b += (b.indexOf(".") == -1 ? "." : "") + String(Math.pow(10, c)).substr(1);
		b = b.substr(0, b.indexOf(".") + c + 1)
	}
	return b
}

function getMontosCalculados(b, c) {
	var a = {};
	a.importeR = Number(redondea(b, 2));
	a.igvR = Number(redondea(b * c, 2));
	a.total = Number(redondeaMonto(redondea(a.igvR + b, 2)));
	a.redondeo = Number(redondea(a.igvR + b - a.total, 2));
	a.importeR = a.importeR.toFixed(2);
	a.igvR = a.igvR.toFixed(2);
	a.total = a.total.toFixed(2);
	a.redondeo = a.redondeo.toFixed(2);
	return a
}

function calcularCuotaFijaConvenio_SISGECO(f, c, b) {
	var a;
	if (b > 0) {
		var e = 1 + b;
		var d = Math.pow(e, c);
		a = (f * b * d) / (d - 1)
	} else {
		a = f / c
	}
	return a
}

function calcularNumCuotasConvenio_SISGECO(g, b, a) {
	var f;
	if (a > 0) {
		var c = 1 + a;
		var d = b / (g * a);
		var e = d / (d - 1);
		f = Math.log(e) / Math.log(c)
	} else {
		f = g / b
	}
	return Math.round(f)
}

function redondeaMontoCircularAnterior(c) {
	var b = c;
	var d = (((parseInt(b * 10, 10)) + ((((b * 10) - (parseInt(b * 10, 10))) * 10) < 5 ? 0 : 0.5)) / 10);
	return redondea(d, 2)
}

function esMontoTotalConRedondeoAnterior(c) {
	var b = c;
	var d = (((b * 10) - (parseInt(b * 10, 10))) * 10);
	if (d === 5) {
		return true
	} else {
		return false
	}
}

function redondeaMonto(c) {
	var b = c;
	var d = (parseInt(b * 10, 10)) / 10;
	return redondea(d, 2)
}

function obtenerRedondeoCircularAnterior(c) {
	var b = c;
	var d = (Math.round(b * 100)) % 10;
	d = Math.abs(d) >= 5 ? (d - 5) : d;
	d = -(d / 100);
	return redondea(d, 2)
}

function obtenerRedondeo(c) {
	var b = c;
	var d = (Math.round(b * 100)) % 10;
	d = -(d / 100);
	return redondea(d, 2)
}

function getFecha() {
	var a = new Date();
	return a.getDate() + "/" + (a.getMonth() + 1) + "/" + a.getFullYear()
}

function evaluaDireccion(i, m, g, n, c, b, f, a, k) {
	var j = "";
	var d = {};
	var e = "NO SE PUEDE RESOLVER EN DIRECCI&Oacute;N DEL PREDIO: MZN Y LOTE O SOLO N&Uacute;MERO ";
	d.error = null;
	d.dir = null;
	if (m === null || i === null || $.trim(i).length === 0 || $.trim(m).length === 0) {
		j = "ZONA"
	}
	if (n === null || g === null || $.trim(n).length === 0 || $.trim(g).length === 0) {
		if (j.length > 0) {
			j = j + " Y VIA"
		} else {
			j = "VIA"
		}
	}
	if (j.length > 0) {
		d.error = "CAMPOS NULOS O VAC&Iacute;OS: " + j;
		return d
	}
	if (i === null || g === null || m === null || n === null || c === null || b === null || f === null) {
		d.error = "EXISTEN CAMPOS NULOS";
		return d
	}
	i = $.trim(i);
	g = $.trim(g);
	m = $.trim(m);
	n = $.trim(n);
	c = $.trim(c);
	b = $.trim(b);
	f = $.trim(f);
	var h = "";
	var l = "";
	if (a !== null && $.trim(a).length > 0) {
		h = " Dep. " + a
	}
	if (k !== null && $.trim(k).length > 0) {
		l = " Pis. " + k
	}
	if (c.length === 0 && b.length === 0 && f.length === 0) {
		d.error = "DATOS NECESARIOS PARA DIRECCI&Oacute;N: MANZANA Y LOTE O SOLO N&Uacute;MERO ";
		return d
	}
	if (f.length > 0) {
		if ((c.length > 0 && b.length > 0)) {
			d.dir = g + " " + n + " N&deg; " + f + " - " + i + " " + m + " MZ. " + c + " LT. " + b + l + h;
			d.dir = decodificaHtml(d.dir);
			d.dir = d.dir.toUpperCase();
			return d
		} else {
			if (c.length === 0 && b.length === 0) {
				d.dir = g + " " + n + " N&deg; " + f + " - " + i + " " + m + l + h;
				d.dir = decodificaHtml(d.dir);
				d.dir = d.dir.toUpperCase();
				return d
			} else {
				d.error = e;
				return d
			}
		}
	} else {
		if (c.length > 0 && b.length > 0) {
			d.dir = g + " " + n + " - " + i + " " + m + " MZ. " + c + " LT. " + b + l + h;
			d.dir = decodificaHtml(d.dir);
			d.dir = d.dir.toUpperCase();
			return d
		} else {
			d.error = e;
			return d
		}
	}
}

function evaluaDireccionFicha(k, o, j, p, g, e, b, c, m, i) {
	var l = "";
	var f = {};
	var h = "NO SE PUEDE RESOLVER EN DIRECCI&Oacute;N DEL PREDIO: MZN Y LOTE O SOLO N&Uacute;MERO ";
	f.error = null;
	f.dir = null;
	if (o === null || k === null || $.trim(k).length === 0 || $.trim(o).length === 0) {
		l = "ZONA"
	}
	if (p === null || j === null || $.trim(p).length === 0 || $.trim(j).length === 0) {
		if (l.length > 0) {
			l = l + " Y VIA"
		} else {
			l = "VIA"
		}
	}
	if (l.length > 0) {
		f.error = "CAMPOS NULOS O VAC&Iacute;OS: " + l;
		return f
	}
	if (k === null || j === null || o === null || p === null || e === null || b === null || g === null) {
		f.error = "EXISTEN CAMPOS NULOS";
		return f
	}
	k = $.trim(k);
	j = $.trim(j);
	o = $.trim(o);
	p = $.trim(p);
	e = $.trim(e);
	b = $.trim(b);
	g = $.trim(g);
	var a = "";
	var n = "";
	var d = "";
	if (c !== null && $.trim(c).length > 0) {
		a = " Block " + c
	}
	if (m !== null && $.trim(m).length > 0) {
		n = " Pis. " + m
	}
	if (i !== null && $.trim(i).length > 0) {
		d = " Num. " + i
	}
	if (e.length === 0 && b.length === 0 && g.length === 0) {
		f.error = "DATOS NECESARIOS PARA DIRECCI&Oacute;N: MANZANA Y LOTE O SOLO N&Uacute;MERO ";
		return f
	}
	if (g.length > 0) {
		if ((e.length > 0 && b.length > 0)) {
			f.dir = j + " " + p + " N&deg; " + g + " - " + k + " " + o + " MZ. " + e + " LT. " + b + a + n + d;
			f.dir = decodificaHtml(f.dir);
			f.dir = f.dir.toUpperCase();
			return f
		} else {
			if (e.length === 0 && b.length === 0) {
				f.dir = j + " " + p + " N&deg; " + g + " - " + k + " " + o + a + n + d;
				f.dir = decodificaHtml(f.dir);
				f.dir = f.dir.toUpperCase();
				return f
			} else {
				f.error = h;
				return f
			}
		}
	} else {
		if (e.length > 0 && b.length > 0) {
			f.dir = j + " " + p + " - " + k + " " + o + " MZ. " + e + " LT. " + b + a + n + d;
			f.dir = decodificaHtml(f.dir);
			f.dir = f.dir.toUpperCase();
			return f
		} else {
			f.error = h;
			return f
		}
	}
}

function getItemFromLisObjtWithID(b, c) {
	for (var a in b) {
		if ($.trim(b[a].id) == $.trim(c)) {
			return b[a]
		}
	}
	return null
}

function depCompDir(a, c) {
	for (var b in c) {
		$(c[b]).keypress(function(d) {
			$(a).val("")
		})
	}
}
$.fn.setDataJQrid = function(a) {
	$(this).jqGrid("setGridParam", {
		data: a
	});
	$(this).trigger("reloadGrid")
};
$.fn.crearTabs = function(a) {
	$(this).tabs({
		show: function(f, g) {
			if (a != undefined && a != null) {
				var e = a.selects;
				if (e != undefined && e != null) {
					for (var d in e) {
						if (e[d].index == g.index) {
							$(e[d].input).focus();
							var b = e[d].event;
							if (b != undefined && b != null) {
								b()
							}
							return
						}
					}
				}
			}
			var h = "#" + g.panel.id;
			var c = $(h + " input,textarea,select").not("[readonly]").not("[disabled]").filter(":visible:first");
			$(c).focus()
		}
	})
};

function getItemFromJQGRID(idJQGRID, id) {
	var lista = [];
	lista = eval($(idJQGRID).getGridParam("data"));
	return getItemFromLisObjtWithID(lista, id)
}
jQuery.addFuncBuscar = function(a) {
	$(a).setGridParam({
		ignoreCase: true
	});
	$(a).jqGrid("filterToolbar", {
		stringResult: true,
		searchOnEnter: false,
		defaultSearch: "cn"
	})
};
jQuery.addBtnImprimir = function(d, b, c) {
	var a = $(d).getGridParam("pager");
	jQuery(d).navGrid(a, {
		edit: false,
		add: false,
		del: false,
		search: false,
		refresh: false
	}).navButtonAdd(a, {
		caption: (b === null || b === undefined) ? "Imprimir" : b,
		buttonicon: "ui-icon-print",
		onClickButton: function() {
			$.imprimirJQGrid(d, c)
		},
		position: "last"
	})
};
jQuery.addLabelImprimir = function(d, b, c) {
	var a = $(d).getGridParam("pager");
	jQuery(d).navGrid(a, {
		edit: false,
		add: false,
		del: false,
		search: false,
		refresh: false
	}).navButtonAdd(a, {
		caption: (b === null || b === undefined) ? "Imprimir: " : "",
		buttonicon: "ui-icon-blank",
		position: "last"
	})
};
jQuery.addBtnExportar = function(d, a, c, b) {
	$(d).navButtonAdd(a, {
		caption: c,
		buttonicon: (c == "PDF") ? "ui-icon-document" : ((c == "XLS") ? "ui-icon-calculator" : "ui-icon-document"),
		onClickButton: function() {
			if ($(d).getGridParam("reccount") > 0) {
				b(c)
			}
		},
		position: "last"
	})
};
jQuery.addBtnExportarExcelBasico = function(d, a, c, b) {
	$(d).navButtonAdd(a, {
		caption: c,
		buttonicon: (c == "PDF") ? "ui-icon-document" : ((c == "XLS") ? "ui-icon-calculator" : "ui-icon-document"),
		onClickButton: function() {
			if ($(d).getGridParam("reccount") > 0) {
				exportarExcelBasico(d.replace("#", ""), b)
			}
		},
		position: "last"
	})
};

function exportarExcelBasico(c, a) {
	var b = XLSX.utils.table_to_book(document.getElementById(c));
	XLSX.writeFile(b, a + ".xlsx")
}
jQuery.addBtnAtras = function(e, a, d) {
	var c = $(e).getGridParam("pager");
	jQuery(e).navGrid(c, {
		edit: false,
		add: false,
		del: false,
		search: false,
		refresh: false
	}).navButtonAdd(c, {
		caption: (a === null || a === undefined) ? "Atr\xE1s" : "",
		buttonicon: "ui-icon-arrowreturnthick-1-w",
		onClickButton: function() {
			if (d !== null && d !== undefined) {
				d()
			}
		},
		position: "last",
		left: "40px"
	})
};

function setMaxLengthToTextNumDoc(c, a) {
	var b = tamanioTipoDocCliente($(c).val());
	$(a).attr("maxlength", b)
}

function getCategoriasFromListTO(b) {
	var a = [];
	$.each(b, function(d, c) {
		var e = c.tipo;
		a.push(e)
	});
	return a.join(", ")
}

function getDescripcionCategoriasFromListTO(b) {
	var a = [];
	$.each(b, function(d, c) {
		var e = c.descripcion;
		a.push(e)
	});
	return a.join(", ")
}

function getCategoriasWithCantUnidUsoFromListTO(c, b) {
	var a = [];
	$.each(c, function(e, d) {
		var f = d.tipo + "/" + b;
		a.push(f)
	});
	return a.join(", ")
}

function ajaxGeneral(a, h, f, e, b, g, c, i) {
	var d = "";
	$.ajax({
		type: "POST",
		url: "seguridadComercial/" + a,
		async: (c !== undefined && c !== null && c !== "") ? c : true,
		data: h,
		beforeSend: function() {
			f()
		},
		success: function(j) {
			e(j)
		},
		error: function(k, m, l) {
			if (k.status == 404) {
				l = "RECURSO " + l
			}
			if (k.status == 500) {
				l = "RECURSO " + l
			}
			var j = "<span class='lbExcpErr'>" + l + "</span>";
			b(k, m, j);
			if (i !== undefined && i === true) {
				return
			}
			gotoHead()
		},
		complete: function() {
			g()
		}
	})
}

function ajaxGeneralMejorado(h, b, i, a, l, g, f, e, j, d, k) {
	console.log("FORM DATA: " + (l instanceof FormData));
	var c = {
		type: "POST",
		url: a.indexOf("servicioWeb/") !== -1 ? a : "seguridadComercial/" + a,
		async: (d !== undefined && d !== null && d !== "") ? d : true,
		data: l,
		beforeSend: function() {
			if (g != null) {
				g()
			}
			setMensaje("#" + h[0], h[1], 1);
			if (b != null) {
				$(b).button("option", "disabled", true)
			}
		},
		success: function(m) {
			if (f != null) {
				f(m, "#" + h[0])
			}
			if (i != null && JSON.parse(m).id == 1) {
				var n = JSON.parse(JSON.parse(m).data);
				console.log(n);
				if (i[1] == 0) {
					$("#" + i[0]).clearGridData()
				}
				if (i[1] == 0) {
					$("#" + i[0]).jqGrid("setGridParam", {
						data: n
					})
				}
				if (i[1] == 1) {
					$("#" + i[0]).addRowData($("#" + i[0]).getGridParam("records") + 1, n, "last")
				}
				if (i[1] == 2) {
					$("#" + i[0]).delRowData(i[2]);
					$("#" + i[0]).addRowData($("#" + i[0]).getGridParam("records") + 1, n, "last")
				}
				if (i[1] == 3) {
					$("#" + i[0]).delRowData(n)
				}
				$("#" + i[0]).trigger("reloadGrid")
			}
		},
		error: function(n, p, o) {
			if (n.status == 404) {
				o = "RECURSO " + o
			}
			if (n.status == 500) {
				o = "RECURSO " + o
			}
			var m = "<span class='lbExcpErr'>" + o + "</span>";
			setMensaje("#" + h[0], m, 0);
			if (e != null) {
				e(n, p, m)
			}
			if (k !== undefined && k === true) {
				return
			}
			gotoHead()
		},
		complete: function() {
			if (j != null) {
				j()
			}
			if (b != null) {
				$(b).button("option", "disabled", false)
			}
		}
	};
	if (l instanceof FormData) {
		c.processData = false;
		c.contentType = false
	}
	$.ajax(c)
}

function ejecutarSuccessDefaultMejorado(i, g, d, c, e, l, b, k, j) {
	var f = "";
	try {
		if (g.indexOf("LA SESI&Oacute;N HA TERMINADO") === -1) {
			var a = JSON.parse(g);
			switch (a.id) {
				case 1:
					f = "<span class='lbinfo2'>" + a.mensaje + "</span>";
					if (d != null) {
						d(f, a.data)
					}
					setMensaje(i, f, 0);
					if (l !== undefined && l === true) {
						break
					}
					break;
				case 2:
					f = "<span class='lbFracaso'>" + a.mensaje + "</span>";
					if (c != null) {
						c(f, a.data)
					}
					setMensaje(i, f, 0);
					if (b !== undefined && b === true) {
						break
					}
					break;
				case 3:
					f = "<span class='lbExcpErr'>" + a.mensaje + "</span>";
					if (e != null) {
						e(f)
					}
					setMensaje(i, f, 0);
					if (k !== undefined && k === true) {
						break
					}
					break
			}
			if (j !== undefined && j !== null && j === true) {
				gotoHead()
			}
		} else {
			mensajeSesionExpirada()
		}
	} catch (h) {
		console.log("error: " + h);
		f = msjErrorJSONData;
		if (e != null) {
			e(f)
		}
		setMensaje(i, f, 0)
	}
}

function ejecutarSuccessDefault(g, d, c, e, k, b, j, i) {
	var f = "";
	try {
		if (g.indexOf("LA SESI&Oacute;N HA TERMINADO") === -1) {
			var a = JSON.parse(g);
			switch (a.id) {
				case 1:
					f = "<span class='lbinfo2'>" + a.mensaje + "</span>";
					d(f, a.data);
					if (k !== undefined && k === true) {
						break
					}
					break;
				case 2:
					f = "<span class='lbFracaso'>" + a.mensaje + "</span>";
					c(f, a.data);
					if (b !== undefined && b === true) {
						break
					}
					break;
				case 3:
					f = "<span class='lbExcpErr'>" + a.mensaje + "</span>";
					e(f);
					if (j !== undefined && j === true) {
						break
					}
					break
			}
			if (i !== undefined && i !== null && i === true) {
				gotoHead()
			}
		} else {
			mensajeSesionExpirada()
		}
	} catch (h) {
		console.log("error: " + h);
		f = msjErrorJSONData;
		e(f)
	}
}

function mensajeSesionExpirada() {
	$("#dialog-redirect-sesion-terminada").dialog("destroy");
	$("#dialog-redirect-sesion-terminada").dialog({
		autoOpen: true,
		height: 160,
		width: 280,
		modal: true,
		resizable: false,
		open: function(a, b) {
			$($(this)).parent().children().children(".ui-dialog-titlebar-close").hide()
		},
		buttons: {
			Aceptar: function() {
				$(this).dialog("close");
				location = "redirectSession.htm";
				return false
			}
		}
	});
	$("#dialog-redirect-sesion-terminada").dialog("open")
}

function peticionAjaxSesionInvalida(a) {
	if (a.indexOf("LA SESI&Oacute;N HA TERMINADO") > -1) {
		mensajeSesionExpirada()
	}
}

function adButtonDialog(a) {
	console.log(a);
	var b = $(a.dialog).dialog("option", "buttons");
	$.each(b, function(d, c) {
		if (c.text === a.buttonText) {
			console.log(c);
			c.disabled = !a.habilitado
		}
	});
	$(a.dialog).dialog("option", "buttons", b)
}

function crearDialogMensajeConfirmacion(c, k, j, b, i, d, q, m, g, o, p) {
	var n = (d !== null && d !== "") ? d : 320;
	var l = (q !== null && q !== "") ? q : 140;
	var f = (p !== undefined && p !== null && p !== "") ? p : "MENSAJE DE CONFIRMACI&Oacute;N";
	var e = (m !== undefined && m !== null && m !== "") ? m : "Aceptar";
	var a = (g !== undefined && g !== null && g !== "") ? g : "Cancelar";
	$(c).dialog({
		closeOnEscape: false,
		autoOpen: false,
		height: l,
		width: n,
		resizable: false,
		modal: true,
		title: f,
		open: function() {
			$(".ui-dialog-titlebar-close").hide();
			if (k !== null & k !== "") {
				k()
			} else {
				$(c).html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + i + "</span></strong></p>")
			}
		},
		buttons: [{
			id: "btn" + c.split("-")[1] + "_aceptar",
			text: e,
			click: function() {
				if (j !== null & j !== "") {
					j()
				}
				if (o == undefined || o == null || o === true) {
					$(this).dialog("close")
				}
			}
		}, {
			id: "btn" + c.split("-")[1] + "_cancelar",
			text: a,
			click: function() {
				if (b !== null & b !== "") {
					b()
				}
				if (o == undefined || o == null || o === true) {
					$(this).dialog("close")
				}
			}
		}]
	})
}

function crearDialogMensajeConfirmacionTresOpciones(p, f, d, g, i, o, m, t, b, e, l, n, s) {
	var k = (o !== null && o !== "") ? o : 400;
	var r = (m !== null && m !== "") ? m : 140;
	var j = (l !== undefined && l !== null && l !== "") ? l : "MENSAJE DE CONFIRMACI&Oacute;N";
	var a = (t !== undefined && t !== null && t !== "") ? t : "Si";
	var c = (b !== undefined && b !== null && b !== "") ? b : "No";
	var q = (n !== undefined && n !== null && n !== "") ? n : "Cancelar";
	$(p).dialog({
		closeOnEscape: false,
		autoOpen: false,
		height: r,
		width: k,
		resizable: false,
		modal: true,
		title: j,
		open: function() {
			$(".ui-dialog-titlebar-close").hide();
			if (f !== null & f !== "") {
				f()
			} else {
				$(p).html("<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + i + "</span></strong></p>")
			}
		},
		buttons: [{
			text: a,
			click: function() {
				if (d !== null & d !== "") {
					d()
				}
				if (e == undefined || e == null || e === true) {
					$(this).dialog("close")
				}
			}
		}, {
			text: c,
			click: function() {
				if (g !== null & g !== "") {
					g()
				}
				if (e == undefined || e == null || e === true) {
					$(this).dialog("close")
				}
			}
		}, {
			text: q,
			click: function() {
				if (s !== null & s !== "") {
					s()
				}
				if (e == undefined || e == null || e === true) {
					$(this).dialog("close")
				}
			}
		}]
	})
}

function crearDialogInformacion(b, f, c, k, e, j) {
	var i = (c !== null && c !== "") ? c : 320;
	var g = (k !== null && k !== "") ? k : 140;
	var d = (j !== undefined && j !== null && j !== "") ? j : "MENSAJE DE INFORMACI&Oacute;N";
	var a = (e !== undefined && e !== null && e !== "") ? e : "Cancelar";
	$(b).dialog({
		closeOnEscape: false,
		autoOpen: false,
		height: g,
		width: i,
		resizable: false,
		modal: true,
		title: d,
		open: function() {
			$(".ui-dialog-titlebar-close").hide();
			if (f !== null & f !== "") {
				f()
			}
		},
		buttons: [{
			text: a,
			click: function() {
				$(this).dialog("close")
			}
		}]
	})
}

function bloqueaContenedorProgressBar(b, a) {
	var c = a.replace("#", "");
	$(a).css({
		width: "420px",
		margin: "auto"
	});
	$(a).html("<center><p style='color:#0489B1;font-size:12px;font-weight: bold;' id='" + c + "_mensaje'>Cargando...</p></center><center><div id='" + c + "_progressbar'></div></center>");
	$(a + "_progressbar").progressbar({
		value: false
	});
	$(b).block({
		message: $(a),
		fadeIn: 0,
		fadeOut: 600,
		css: {
			padding: 10,
			margin: 0,
			width: "60%",
			top: "20%",
			left: "20%",
			textAlign: "center",
			color: "#000",
			border: "1px solid #FFF",
			backgroundColor: "#FFF",
			"border-radius": "8px",
			cursor: "wait"
		}
	})
}

function desbloqueaContenedorProgressBar(a) {
	setTimeout(function() {
		$(a).unblock()
	}, 1000)
}

function setValorMensajeProgressBar(a, c, b) {
	$(a + "_progressbar").progressbar("value", c);
	if (b != null && b != undefined) {
		$(a + "_mensaje").html("TOTAL COMPLETADO " + c.toFixed() + " % [ " + b + " ]")
	} else {
		$(a + "_mensaje").html("COMPLETADO " + c.toFixed() + " % ")
	}
}

function isNumeric(a) {
	return (a - 0) == a && a.length > 0
}

function isNotVacio(a) {
	if (($.trim(a)).length > 0) {
		return true
	} else {
		return false
	}
}

function validaRUC(b) {
	var a = false;
	metodosJava.validarRUC(b, {
		callback: function(c) {
			a = c
		},
		async: false
	});
	return a
}

function obtenerfechaAPartirDeNumeroDeDias(b) {
	var a = "";
	metodosJava.obtenerfechaAPartirDeNumeroDeDias(b, {
		callback: function(c) {
			a = c
		},
		async: false
	});
	return a
}

function isMontoValidoPagoChequeTransferencia(a) {}

function saltoSiguienteNumDoc(f, a, c, e, d, b) {
	$(f).keypress(function(j) {
		var h = j.which || j.keyCode;
		if (h == 13 || h == 9) {
			var i = parseInt($(f).attr("maxlength"), 10);
			if (i != $(f).val().length) {
				$(f).focus();
				e("DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + i + " N&Uacute;MEROS");
				return false
			}
			if (b !== null) {
				filtroCarNum(b, f)
			}
			var k = $.trim($(c).val());
			var g = $.trim($(f).val());
			if (k == "2") {
				var l = validaRUC($.trim($(f).val()));
				if (!l) {
					$(f).focus();
					e("RUC INV&Aacute;LIDO");
					return false
				}
			} else {
				$(a).focus()
			}
			d(k, g);
			return false
		}
		return true
	});
	if (b !== null) {
		switch (b) {
			case "car":
				$(f).blur(function() {
					setNoComillasJQ(f)
				});
				break;
			case "num":
				$(f).blur(function() {
					setSoloNumerosJQ(f)
				});
				break
		}
	}
}

function cargaDatosCliente(d, h, e, n, f, k, g, b, o, j, m, c, i, a, l) {
	saltoSiguiente(n, f, "doc");
	$(i).hide();
	cargaDataAutoComp(d, h, e, n, function(p) {
		setMaxLengthToTextNumDoc(h, n);
		verificarTipoDocCliente(p, n, c, i);
		jQuery.isFunction(a) && a(p)
	}, 1, null);
	$(b).attr("disabled", true);
	$(l).attr("disabled", true);
	o();
	$(f).click(function() {
		if ($.trim($(f).attr("value")) == "NUEVO") {
			$(b).attr("disabled", true);
			$(l).attr("disabled", true);
			$(g).attr("disabled", false);
			$(n).attr("readonly", false);
			$(b).val("");
			$(l).val("");
			$(f).attr("value", "BUSCAR");
			$(f).button({
				label: "BUSCAR"
			});
			estilizaBoton(f, BTN.BUSCAR);
			$(n).focus();
			o();
			return
		}
		if ($(h).val().length === 0) {
			$(k).html("<span class='lbFracaso'>INGRESE EL TIPO DE DOCUMENTO</span>");
			$(h).focus();
			return
		}
		if ($(h).val().length === 0) {
			$(k).html("<span class='lbFracaso'>INGRESE EL N&Uacute;MERO DE DOCUMENTO</span>");
			$(h).focus();
			return
		}
		var q = $(n).attr("maxlength");
		if ($(n).val().length != q) {
			console.log($(n).val().length + " - " + q);
			$(k).html("<span class='lbFracaso'>DOCUMENTO INV&Aacute;LIDO, DEBE TENER " + q + " N&Uacute;MEROS</span>");
			$(n).focus();
			return
		}
		if ($(h).val() == TIPO_DOCUMENTO.RUC || $(h).val() == 6) {
			var r = validaRUC($.trim($(n).val()));
			if (!r) {
				$(k).html("<span class='lbFracaso'>RUC INV&Aacute;LIDO</span>");
				$(n).focus();
				return
			}
		}
		var p = false;
		ajaxGeneral("buscarClientePK.htm", {
			idCliente: $(n).val(),
			tipoDocumento: $(h).val()
		}, function() {
			$(b).attr("disabled", true);
			$(g).attr("disabled", true);
			$(l).attr("disabled", true);
			$(b).val("");
			$(l).val("");
			$(f).button("option", "disabled", true);
			$(k).html("<span class='lbinfo'>BUSCANDO CLIENTE...</span>")
		}, function(s) {
			ejecutarSuccessDefault(s, function(t, v) {
				p = true;
				var u = JSON.parse(v);
				$(k).html(t);
				if (u.informadoInfocorp) {
					$("#dialogo-informadoInfocorp").dialog("open")
				}
				j(u, $(h).val())
			}, function(t) {
				$(k).html("<span class='lbinfo'>" + t + "</span>")
			}, function(t) {
				$(k).html(t)
			}, true)
		}, function(u, s, t) {
			$(k).html(t)
		}, function() {
			$(f).button("option", "disabled", false);
			$(g).attr("disabled", true);
			$(b).attr("disabled", p);
			$(l).attr("disabled", false);
			$(n).attr("readonly", true);
			$(f).attr("value", "NUEVO");
			$(f).button({
				label: "NUEVO"
			});
			estilizaBoton(f, BTN.NUEVO);
			if (!p) {
				m($(h).val())
			} else {
				$("#btnSiguienteRSP_Cat").focus()
			}
		})
	})
}

function agregaItemTodos(a) {
	return (a).concat({
		id: "-1",
		descripcion: "TODOS"
	})
}

function agregaItemTodasIntervenciones(a) {
	return (a).concat({
		id: "0",
		descripcion: "TODAS LAS INTERVENCIONES"
	})
}

function agregaItemTodasCategorias(a) {
	return (a).concat({
		id: "-1",
		descripcion: "TODAS LAS CATEGOR\xCDAS"
	})
}
verificarCambiosAC("#txtIdDistritoAGM_Cat", ["#txtDescDistritoAGM_Cat", "#txtIdGrupoAGM_Cat", "#txtDescGrupoAGM_Cat", "#txtNumInscripcionAGM_Cat"], function() {
	$("#txtNumInscripcionAGM_Cat").attr("readonly", true);
	$("#btnAgregarAGM_Cat").button("option", "disabled", true);
	$("#txtIdGrupoAGM_Cat").attr("readonly", true)
});

function registrarFechasDependientes(g, e, d, c, l, k) {
	var j = "#".concat(g);
	if (e != undefined && e != null) {
		j = j.concat(",#".concat(e))
	}
	if (d != undefined && d != null) {
		j = j.concat(",#".concat(d))
	}
	var h = new Date;
	var a;
	if (l != undefined && l != null) {
		h = l
	}
	var m = {
		changeMonth: true,
		changeYear: true,
		numberOfMonths: 1,
		dateFormat: "dd/mm/yy",
		maxDate: h,
		onSelect: function(f) {
			if (this.id == g) {
				var n = $("#" + g).datepicker("getDate");
				a.not(this).datepicker("option", "minDate", n)
			}
			if (c != undefined && c != null) {
				c(f, this)
			}
		}
	};
	var i = {
		changeMonth: true,
		changeYear: true,
		numberOfMonths: 1,
		dateFormat: "dd/mm/yy",
		minDate: h,
		onSelect: function(f) {
			if (this.id == g) {
				var n = $("#" + g).datepicker("getDate");
				a.not(this).datepicker("option", "minDate", n)
			}
			if (c != undefined && c != null) {
				c(f, this)
			}
		}
	};
	var b;
	if (k != undefined && k != null && k === true) {
		b = m
	} else {
		b = i
	}
	a = $(j).datepicker(b)
}

function estilizaFileInput(a) {
	$(a).filestyle({
		image: "imagenes/examinar.png",
		imageheight: 20,
		imagewidth: 25,
		width: 100
	})
}

function setMensaje(c, a, b, d) {
	switch (b) {
		case 0:
			$(c).html("<span>" + a + "</span>");
			break;
		case 1:
			$(c).html("<span class=\u0027lbinfo\u0027>" + a + "</span>");
			break;
		case 2:
			$(c).html("<span class=\u0027lbinfo2\u0027>" + a + "</span>");
			break;
		case 3:
			if (!d) {
				gotoHead()
			}
			$(c).html("<span class=\u0027lbFracaso\u0027>" + a + "</span>");
			break;
		case 4:
			if (!d) {
				gotoHead()
			}
			$(c).html("<span class=\u0027lbError\u0027>" + a + "</span>");
			break;
		default:
			gotoHead();
			$(c).html("TIPO MENSAJE NO ESPECIFICADO");
			break
	}
}

function verificarTipoDocCliente(b, d, c, a) {
	maxlengthTipoDocCliente(b, d);
	switch ($.trim(b)) {
		case "1":
			$(a).hide();
			$(c).show();
			break;
		case "2":
			$(a).show();
			$(c).hide();
			break;
		case "6":
			$(a).show();
			$(c).hide();
			break;
		case "3":
			$(a).hide();
			$(c).show();
			break;
		case "9":
			$(a).hide();
			$(c).show();
			break;
		case "7":
			$(a).hide();
			$(c).show();
			break;
		case "4":
			$(a).hide();
			$(c).show();
			break
	}
}

function maxlengthTipoDocCliente(c, b) {
	var a = tamanioTipoDocCliente(c);
	if ($(b).val().length > a) {
		$(b).val("")
	}
	$(b).attr("maxlength", a)
}

function tamanioTipoDocCliente(b) {
	var a = 0;
	switch ($.trim(b)) {
		case "1":
			a = 8;
			break;
		case "2":
			a = 11;
			break;
		case "6":
			a = 11;
			break;
		case "7":
			a = 11;
			break;
		case "3":
			a = 9;
			break;
		case "4":
			a = 12;
			break;
		case "9":
			a = 15;
			break
	}
	return parseInt(a)
}

function funcion_buscar_cliente(b, a, f, g, e, d) {
	var c = {
		idCliente: b,
		tipoDocumento: a
	};
	ajaxGeneral("buscarClientePK.htm", c, f, g, e, d)
}

function crearTablaMAS_Com(e, b) {
	var d = ["N\u00B0 Solicitud", "Estado Tiempo Atencion", "N\u00B0 Solicitud", "Suministro", "D&iacute;as", "Fecha Registro", "Fecha Seguimiento", "Fecha Vencimiento", "Serv. Solicitados", "Serv. Solicitados Completo", "Area Anterior", "Tarea Realizada", "Area Actual", "Tarea Pendiente", "Estado", "Derivar"];
	var a = [{
		name: "id",
		index: "id",
		width: 1.5,
		align: "center",
		hidden: true,
		search: false,
		key: true
	}, {
		name: "estadoTiempoAtencion",
		index: "estadoTiempoAtencion",
		width: 2,
		align: "center",
		hidden: true,
		search: false
	}, {
		name: "acc",
		index: "acc",
		width: 50,
		align: "center"
	}, {
		name: "numInscripcion",
		index: "numInscripcion",
		sorttype: "int",
		width: 60,
		align: "center"
	}, {
		name: "tiempoAtencionCola",
		index: "tiempoAtencionCola",
		width: 30,
		align: "center"
	}, {
		name: "fechaRegistro",
		index: "fechaRegistro",
		width: 55,
		align: "center"
	}, {
		name: "fechaSeguimiento",
		index: "fechaSeguimiento",
		width: 55,
		align: "center"
	}, {
		name: "fechaVencimientoSolicitud",
		index: "fechaVencimientoSolicitud",
		width: 55,
		align: "center"
	}, {
		name: "serviciosSolicitados",
		index: "serviciosSolicitados",
		width: 80,
		align: "center"
	}, {
		name: "serviciosSolicitadosCompleto",
		index: "serviciosSolicitadosCompleto",
		width: 66,
		hidden: true
	}, {
		name: "idAreaActualTDesc",
		index: "idAreaActualTDesc",
		width: 70,
		align: "center"
	}, {
		name: "tareaAreaActual",
		index: "tareaAreaActual",
		width: 80,
		align: "left"
	}, {
		name: "idAreaSiguienteTDesc",
		index: "idAreaSiguienteTDesc",
		width: 70,
		align: "center"
	}, {
		name: "tareaAreaSiguiente",
		index: "tareaAreaSiguiente",
		width: 80,
		align: "center"
	}, {
		name: "descEstadoDocumento",
		index: "descEstadoDocumento",
		width: 50,
		align: "center"
	}, {
		name: "codigo",
		index: "codigo",
		width: 30,
		align: "center",
		search: false
	}];
	tableToGrid(e, {
		colNames: d,
		colModel: a,
		width: 750,
		caption: "Solicitudes",
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 15,
		rowList: [10, 15, 20],
		viewrecords: true,
		viewGrid: true,
		hidegrid: false,
		sortname: "tiempoAtencionCola",
		sortorder: "desc",
		pager: b,
		gridComplete: function() {
			cambiarTitle($("#listSolPen_Com").jqGrid("getGridParam", "data"), "listSolPen_Com", "id", "serviciosSolicitados", "serviciosSolicitadosCompleto")
		}
	});
	$.addFuncBuscar(e);
	$(e).trigger("reloadGrid");
	$.addBtnImprimir(e);
	$(e)[0].triggerToolbar()
}

function crearTablaRS_Com(e, b) {
	var d = ["Fecha seguimiento", "Area anterior", "Tarea realizada", "Fecha atencion", "Area actual", "Tarea pendiente"];
	var a = [{
		name: "fecSeg",
		index: "fecSeg",
		width: 3,
		align: "center",
		hidden: true,
		search: false
	}, {
		name: "areaAct",
		index: "areaAct",
		width: 4,
		align: "center"
	}, {
		name: "tarAct",
		index: "tarAct",
		width: 4,
		align: "center"
	}, {
		name: "fecTar",
		index: "fecTar",
		width: 3,
		align: "center"
	}, {
		name: "areaSig",
		index: "areaSig",
		width: 4,
		align: "center"
	}, {
		name: "tarSig",
		index: "tarSig",
		width: 4,
		align: "center"
	}];
	tableToGrid(e, {
		colNames: d,
		colModel: a,
		width: 730,
		caption: "Seguimiento de solicitudes",
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 15,
		rowList: [10, 15, 20],
		viewrecords: true,
		viewGrid: true,
		hidegrid: false,
		pager: b
	});
	$(e).trigger("reloadGrid")
}

function arrancaInicial() {
	$("#tabs_procesos").tabs({
		closable: true,
		collapsible: false,
		remote: false
	});
	$("#tabs_procesos ul li a").each(function(a) {
		var b = $(this).attr("href");
		if (b == "#") {
			$(this).hide()
		}
	});
	$("#ulliPC").width(300);
	$(".fg-button").hover(function() {
		$(this).removeClass("ui-state-default").addClass("ui-state-focus")
	}, function() {
		$(this).removeClass("ui-state-focus").addClass("ui-state-default")
	});
	$("#menuModulos").myMenu({
		content: $("#menuModulos").next().html(),
		flyOut: true,
		width: 180,
		widthHijo: 280
	});
	crearDialog({
		escape: true,
		div: "#dialogo-informadoInfocorp",
		alto: 120,
		ancho: 300,
		titulo: "USUARIO REPORTADO A INFOCORP",
		contenido: "USUARIO POSEE DEUDA CON LA EPS Y HA SIDO REPORTADO A INFOCORP!",
		funcionOpen: null,
		funcionClose: null,
		funcionAceptar: null,
		cerrarDespuesOK: null,
		botones: [{
			text: "Aceptar",
			click: function() {
				$("#dialogo-informadoInfocorp").dialog("close")
			}
		}]
	});
	cargarNotificacionesSISGECO()
}

function crearTabNuevo(c, b, e, f) {
	procesoAbrir = c;
	procesoTemporal = b;
	idArea = e;
	var d = true;
	var a = $("#tabs_procesos").tabs({
		add: function(h, i) {
			a.tabs("select", "#" + i.panel.id);
			if (f != undefined) {
				f(i)
			} else {
				var g = {
					idArea: idArea
				};
				cargaDinamicoComercial_nuevoTab($("#idFlujo_Inicial").val(), procesoAbrir, null, $(i.panel), "div", g)
			}
		},
		select: function(h, i) {
			var j = a.tabs("length");
			for (var g = 0; g < j; g++) {
				a.tabs("url", g, null)
			}
		},
		remove: function(g, h) {}
	});
	$("#tabs_procesos ul li a").each(function(g) {
		if (this.text == procesoTemporal) {
			d = false;
			a.tabs("select", this.hash);
			return false
		}
	});
	if (d == true) {
		$("#tabs_procesos").tabs("add", "a", b)
	}
	return d
}

function clonarObjeto(c) {
	if (c == null || typeof(c) != "object") {
		return c
	}
	var a = c.constructor();
	for (var b in c) {
		a[b] = clonarObjeto(c[b])
	}
	return a
}

function crearPeriodo(d, f, b, j, e, a, c, i, h) {
	cargaDataAutoComp(e.listaMes, d, f, b, i, null, "20002");
	cargaDataAutoComp(e.listaAnio, b, j, a, null, null, "20001");
	if (c != undefined && c != null && c === false) {
		$(d).attr("disabled", true);
		$(d).addClass("txtLabel");
		$(b).attr("disabled", true);
		$(b).addClass("txtLabel")
	}
	if (e.periodo != undefined && e.periodo != null) {
		var g = parseInt(e.periodo.mes) >= 10 ? e.periodo.mes : "0" + e.periodo.mes;
		asignarValorAC(d, f, g, null);
		asignarValorAC(b, j, e.periodo.anio, null)
	}
}

function funcion_ajax_carga_datos_Solicitud(b, a) {
	if ($.trim(b).length < 1) {
		return
	}
	ajaxGeneral("cargarDatos_Solicitud.htm", {
		numSolicitud: b,
		idArea: a
	}, function() {
		$("#btnBuscarSolicitud_AS").blur();
		setMensaje("#mensajeBuscar_AS", "BUSCANDO...", 1);
		$("#btnBuscarSolicitud_AS").button("option", "disabled", true);
		$("#rowEstablecimiento_AS").hide();
		deshabilitarAS_Cat(true);
		limpiarAS_Cat()
	}, function(c) {
		ejecutarSuccessDefault(c, function(g, d) {
			var k = JSON.parse(d);
			$("#mensajeBuscar_AS").html(g);
			$("#txtNumSolicitud_AS").val(b);
			$("#estadoSol_AS").val(k.estadoSolicitud.descripcion);
			$("#codCatastral_AS").val(k.codCatastral);
			$("#nomCliente_AS").val(k.nombreCliente);
			var j = k.servSolicitado,
				h = "";
			try {
				j = JSON.parse(j);
				for (var f = 0; f < j.length; f++) {
					h = h + j[f].ds + "<br/>"
				}
				$("#servSolicitado_AS").html(h)
			} catch (l) {
				$("#servSolicitado_AS").html(k.servSolicitado)
			}
			$("#direccion_AS").val(k.direccion);
			if (k.descripcionEstablecimiento != null && $.trim(k.descripcionEstablecimiento).length > 0) {
				$("#establecimiento_AS").val(k.descripcionEstablecimiento);
				$("#rowEstablecimiento_AS").show()
			}
			deshabilitarAS_Cat(false);
			$("#btnBuscarSolicitud_AS").button("option", "disabled", false);
			$("#txtTareaAreaActual_AS").focus()
		}, function(d) {
			$("#mensajeBuscar_AS").html(d);
			$("#txtNumBuscarSolicitud_AS").focus();
			$("#btnBuscarSolicitud_AS").button("option", "disabled", false)
		}, function(d) {
			$("#mensajeBuscar_AS").html(d);
			$("#btnBuscarSolicitud_AS").button("option", "disabled", false)
		})
	}, function() {
		$("#btnBuscarSolicitud_AS").button("option", "disabled", false)
	}, function() {
		$("#btnBuscarSolicitud_AS").button("option", "disabled", false)
	})
}

function buscarUsuarioSistema(b, g, a, e, d, f) {
	var h = {
		dni: b
	};
	var c = "buscarUsuarioSistema.htm";
	ajaxGeneral(c, h, function() {
		adcoui(g, false);
		setMensaje(a, "BUSCANDO USUARIO...", 1)
	}, function(i) {
		ejecutarSuccessDefault(i, function(j, k) {
			setMensaje(a, j, 2);
			adcoui(g, true);
			d(k)
		}, function(j) {
			setMensaje(a, j, 1);
			f(j);
			adcoui(g, true)
		}, function(j) {
			setMensaje(a, j, 1);
			f(j);
			adcoui(g, true)
		})
	}, function(j, i, k) {
		f(k);
		setMensaje(a, k, 1);
		adcoui(g, true)
	}, function() {
		adcoui(g, !e)
	})
}

function esFechaValida(h, a, b, d) {
	var i, g, e;
	var c = "";
	if (a != null && a != undefined && a) {
		if (h != undefined && h != "") {
			i = h.substring(0, 2);
			g = h.substring(3, 5);
			e = h.substring(6);
			var f = validarSoloMes(g, e);
			if (f == 0) {
				c = "VERIFIQUE FORMATO MES ERRONEO"
			} else {
				if (!validarDiaMes(i, f)) {
					c = "D&Iacute;A NO CORRESPONDE AL MES"
				} else {
					if (!validarAnio(e)) {
						c = "FORMATO DE A&Ntilde;O ERRONEO"
					}
				}
			}
		}
	} else {
		if (b != null && b != undefined && b) {
			g = h.substring(0, 2);
			e = h.substring(3);
			if (validarSoloMes(g, e) == 0) {
				c = "VERIFIQUE FORMATO MES ERRONEO"
			} else {
				if (!validarAnio(e)) {
					c = "FORMATO DE A&Ntilde;O ERRONEO"
				}
			}
		} else {
			if (d != null && d != undefined && d) {
				e = h;
				if (!validarAnio(e)) {
					c = "FORMATO DE A&Ntilde;O ERRONEO"
				}
			}
		}
	}
	return c
}

function validarSoloMes(d, b) {
	var a = parseInt(d);
	var c = parseInt(b);
	switch (a) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			return 31;
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			return 30;
			break;
		case 2:
			if ((c % 100 != 0) && ((c % 4 == 0) || (c % 400 == 0))) {
				return 29
			} else {
				return 28
			}
			break;
		default:
			return 0
	}
}

function validarDiaMes(a, b) {
	if (a > b || a == 0) {
		return false
	}
	return true
}

function validarAnio(a) {
	return a.length == 4 ? true : false
}

function formateaDiaMes(a) {
	return a < 10 ? "0" + a : a
}

function nombresDiasSemana() {
	return [{
		id: 1,
		descripcion: "LUNES"
	}, {
		id: 2,
		descripcion: "MARTES"
	}, {
		id: 3,
		descripcion: "MIERCOLES"
	}, {
		id: 4,
		descripcion: "JUEVES"
	}, {
		id: 5,
		descripcion: "VIERNES"
	}, {
		id: 6,
		descripcion: "SABADO"
	}, {
		id: 7,
		descripcion: "DOMINGO"
	}]
}

function flagRequiereInspeccion(b, c) {
	for (var a in c) {
		if (b == c[a].id) {
			if (c[a].flagRequiereInspeccionOpcional) {
				return null
			} else {
				return c[a].flagRequiereInspeccion
			}
		}
	}
	return false
}

function simularPulsacionTeclaEnCaja(b, a, c) {
	var d = $.Event(b);
	d.keyCode = c;
	$(a).trigger(d)
}
var AREA = {
	CLIENTE: 0,
	MAC: 1,
	COORDINACION_REDES: 2,
	CATASTRO: 3,
	MEDICION: 4,
	FACTURACION: 5,
	COBRANZA: 6,
	CONTABILIDAD: 9,
	RECAUDACION: 10,
	MEDIDORES: 13,
	CAS: 14,
	ANALISIS_CONSUMO: 15,
	VMA: 17,
	OTASS: 19,
	TESORERIA: 24,
	FACTURACION_E: 29,
	COORDINACION_PRODUCCION_DISTRIBUCION: 30,
	GIS: 31
};
jQuery(function(a) {
	var b = ["H", "N", "n", "x", "y", "M", "m", "Y"];
	a.mask.definitions[b[0]] = "[01]";
	a.mask.definitions[b[1]] = "[012345]";
	a.mask.definitions[b[2]] = "[0123456789]";
	a.mask.definitions[b[3]] = "[apAP]";
	a.mask.definitions[b[4]] = "[mM]";
	a.mask.definitions[b[5]] = "[0,1]";
	a.mask.definitions[b[6]] = "[0123456789]";
	a.mask.definitions[b[7]] = "[0123456789]"
});

function iniciaRelojUsuario() {
	iniciarRelojMostrar(T_RELOJ)
}

function iniciarRelojMostrar(a) {
	relojMostrarUsuario = setInterval(function() {
		relojMostrar()
	}, a)
}

function relojMostrar() {
	var a = parseInt($("#horaServAplicacion").val());
	var c = parseInt($("#minutosServAplicacion").val());
	var g = parseInt($("#segundosServAplicacion").val());
	g++;
	if (g == 60) {
		g = 0;
		c++
	}
	if (c == 60) {
		c = 0;
		a++
	}
	if (a == 24) {
		a = 0
	}
	var d = new String(g);
	if (d.length == 1) {
		g = "0" + g
	}
	var b = new String(c);
	if (b.length == 1) {
		c = "0" + c
	}
	var e = new String(a);
	if (e.length == 1) {
		a = "0" + a
	}
	$("#horaServAplicacion").val(a);
	$("#minutosServAplicacion").val(c);
	$("#segundosServAplicacion").val(g);
	var f = a + ":" + c + ":" + g;
	$("#relojInicialSisgeco").text(f)
}

function FechaActual() {
	var b = new Date();
	var d = new String(b.getDate());
	if (d.length === 1) {
		d = "0" + d
	}
	var a = new String(b.getMonth() + 1);
	if (a.length === 1) {
		a = "0" + a
	}
	var c = new String(b.getFullYear());
	return d + "/" + a + "/" + c
}

function horaActual() {
	var a = parseInt($("#horaServAplicacion").val());
	var c = parseInt($("#minutosServAplicacion").val());
	var g = parseInt($("#segundosServAplicacion").val());
	var d = a < 12 ? "am" : "pm";
	g++;
	if (g == 60) {
		g = 0;
		c++
	}
	if (c == 60) {
		c = 0;
		a++
	}
	a = (a == 24) ? 0 : (a > 12 ? a - 12 : a);
	var e = new String(g);
	if (e.length == 1) {
		g = "0" + g
	}
	var b = new String(c);
	if (b.length == 1) {
		c = "0" + c
	}
	var f = new String(a);
	if (f.length == 1) {
		a = "0" + a
	}
	return a + ":" + c + " " + d
}

function crearDiagSelSum(b, a) {
	switch (b) {
		case TIPO_DIALOGO.DIALOG_SUMINISTRO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionSuministro", "#dialogo-seleccionSuministro", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionSuministro",
					alto: 435,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE SUMINISTRO",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSS_Sis").val();
						var e = $("#txtHIdSigBSS_Sis").val();
						limpiarDatosBSS_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionSuministro").dialog("close")
						}
					}]
				});
				cargarDialogSelSum_DIALOG_SUMINISTRO(a)
			});
			break;
		case TIPO_DIALOGO.DIALOG_DOCUMENTO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionDocumento", "#dialogo-seleccionDocumento", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionDocumento",
					alto: 415,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE DOCUMENTO",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSD_Sis").val();
						var e = $("#txtHIdSigBSD_Sis").val();
						limpiarDatosBSD_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionDocumento").dialog("close")
						}
					}]
				});
				cargarDialogSelSum_DIALOG_DOCUMENTO(a)
			});
			break;
		case TIPO_DIALOGO.DIALOG_CONTRATO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionContrato", "#dialogo-seleccionContrato", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionContrato",
					alto: 415,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE CONTRATO",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSC_Sis").val();
						var e = $("#txtHIdSigBSC_Sis").val();
						limpiarDatosBSC_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionContrato").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_CLIENTE:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionCliente", "#dialogo-seleccionCliente", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionCliente",
					alto: 425,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE CLIENTE",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSCl_Sis").val();
						var e = $("#txtHIdSigBSCl_Sis").val();
						limpiarDatosBSCl_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionCliente").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_OFICIO_RPTA:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionOficioRespuesta", "#dialogo-seleccionOficioRespuesta", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionOficioRespuesta",
					alto: 415,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE OFICIO RESPUESTA",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelOR_Mac").val();
						var e = $("#txtHIdSigOR_Mac").val();
						limpiarDatosOR_Mac();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionOficioRespuesta").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_CONVENIO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionConvenio", "#dialogo-seleccionConvenio", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionConvenio",
					alto: 425,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE CONVENIO",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSConv_Sis").val();
						var e = $("#txtHIdSigBSConv_Sis").val();
						limpiarDatosBSConv_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionConvenio").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_RECIBO_FACTURACION:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionReciboFacturacion", "#dialogo-seleccionReciboFacturacion", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionReciboFacturacion",
					alto: 435,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE RECIBO DE FACTURACION",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSRF_Sis").val();
						var e = $("#txtHIdSigBSRF_Sis").val();
						limpiarDatosBSRF_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionReciboFacturacion").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_RECIBO_COLATERAL:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionReciboColateral", "#dialogo-seleccionReciboColateral", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionReciboColateral",
					alto: 425,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE RECIBOS COLATERALES",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSRC_Sis").val();
						var e = $("#txtHIdSigBSRC_Sis").val();
						limpiarDatosBSRC_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionReciboColateral").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_NOTA_PAGO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionNotaPago", "#dialogo-seleccionNotaPago", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionNotaPago",
					alto: 425,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE NOTAS DE PAGO",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSNP_Sis").val();
						var e = $("#txtHIdSigBSNP_Sis").val();
						limpiarDatosBSNP_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionNotaPago").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_ACCION_CON_IMPEDIMENTO_SUMINISTRO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionAccionConImpedimentoSuministro", "#dialogo-seleccionAccionConImpedimetoSuministro", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionAccionConImpedimetoSuministro",
					alto: 435,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE ACCIONES CON IMPEDIMENTOS",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSAIS_Sis").val();
						var e = $("#txtHIdSigBSAIS_Sis").val();
						limpiarDatosBSS_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionAccionConImpedimetoSuministro").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_VISOR_RECIBO_FACTURACION:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorReciboFacturacion", a.dialogo, null, function() {}, function() {}, function() {
				console.log("cc" + a.dialogo);
				var c = "";
				crearDialog({
					escape: true,
					div: a.dialogo,
					alto: 430,
					ancho: 750,
					titulo: "DETALLE DE RECIBO DE FACTURACI&Oacute;N",
					contenido: c,
					funcionOpen: function() {
						obtenerReciboFacturacionVRF_Sis()
					},
					funcionClose: function() {
						limpiarVRF_Sis()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$(a.dialogo).dialog("close")
						}
					}]
				});
				$("#txtHCorRecFacVRF_Sis").val(a.corRecFac);
				$("#txtHCodRecFacVRF_Sis").val(a.codRecFac);
				$("#txtHNumInscripcionVRF_Sis").val(a.numInscripcion);
				$(a.dialogo).dialog("open")
			});
			break;
		case TIPO_DIALOGO.DIALOG_VISOR_NOTA:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorNota", a.dialogo, null, function() {}, function() {}, function() {
				console.log("cc" + a.dialogo);
				var c = "";
				crearDialog({
					escape: true,
					div: a.dialogo,
					alto: 430,
					ancho: 750,
					titulo: "DETALLE DE NOTA",
					contenido: c,
					funcionOpen: function() {
						obtenerVNOTA_Sis()
					},
					funcionClose: function() {
						limpiarVNOTA_Sis()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$(a.dialogo).dialog("close")
						}
					}]
				});
				$("#txtHCorRecFacVNOTA_Sis").val(a.corRecFac);
				$("#txtHCodRecFacVNOTA_Sis").val(a.codRecFac);
				$("#txtHNumInscripcionVNOTA_Sis").val(a.numInscripcion);
				$(a.dialogo).dialog("open")
			});
			break;
		case TIPO_DIALOGO.DIALOG_COMPROBANTE_PAGO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaSeleccionComprobantePago", "#dialogo-seleccionComprobantePago", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionComprobantePago",
					alto: 400,
					ancho: 700,
					titulo: "B&Uacute;SQUEDA DE COMPROBANTE DE PAGO",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSerieSelBCP_Sis").val();
						var e = $("#txtHIdSigBCP_Sis").val();
						limpiarDatosBSS_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionComprobantePago").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.inputSerie, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_GESTION_COBRANZA:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionBusquedaGestionCobranza", "#dialogo-seleccionGestionCobranza", null, function() {}, function() {}, function() {
				var c = "";
				crearDialog({
					escape: true,
					div: "#dialogo-seleccionGestionCobranza",
					alto: 500,
					ancho: 780,
					titulo: "B&Uacute;SQUEDA DE GESTI\xF3N DE COBRANZA",
					contenido: c,
					funcionOpen: function() {},
					funcionClose: function() {
						var d = $("#txtHIdInputSelBSGC_Sis").val();
						var e = $("#txtHIdSigBSGC_Sis").val();
						limpiarDatosBSGC_Sis();
						if (e !== undefined && e !== null && e.length > 0 && $(d).val().length !== 0) {
							d = e
						}
						$(d).focus()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$("#dialogo-seleccionGestionCobranza").dialog("close")
						}
					}]
				});
				simularPulsacionTeclaEnCaja("keypress", a.input, "114")
			});
			break;
		case TIPO_DIALOGO.DIALOG_VISOR_NOTA_COBRANZA:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorNotaCobranza", a.dialogo, null, function() {}, function() {}, function() {
				console.log("cc" + a.dialogo);
				var c = "";
				crearDialog({
					escape: true,
					div: a.dialogo,
					alto: 430,
					ancho: 750,
					titulo: "DETALLE DE NOTA DE COBRANZA",
					contenido: c,
					funcionOpen: function() {
						obtenerVNOTACOBRANZA_Sis()
					},
					funcionClose: function() {
						limpiarVNOTACOBRANZA_Sis()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$(a.dialogo).dialog("close")
						}
					}]
				});
				$("#txtHCorRecFacVNOTACOBRANZA_Sis").val(a.corRecFac);
				$("#txtHCodRecFacVNOTACOBRANZA_Sis").val(a.codRecFac);
				$("#txtHNumInscripcionVNOTACOBRANZA_Sis").val(a.numInscripcion);
				$(a.dialogo).dialog("open")
			});
			break;
		case TIPO_DIALOGO.DIALOG_VISOR_CONVENIO:
			cargaDinamicoComercial_conFuncion($("#idFlujo_Inicial").val(), "accionVisorConvenio", a.dialogo, null, function() {}, function() {}, function() {
				console.log("cc" + a.dialogo);
				var c = "";
				crearDialog({
					escape: true,
					div: a.dialogo,
					alto: 430,
					ancho: 750,
					titulo: "DETALLE DE CONVENIO",
					contenido: c,
					funcionOpen: function() {
						buscarConvenioVCONVENIO_SIS()
					},
					funcionClose: function() {
						limpiarDatosVCONVENIO_SIS()
					},
					funcionAceptar: null,
					cerrarDespuesOK: null,
					botones: [{
						text: "Cancelar",
						click: function() {
							$(a.dialogo).dialog("close")
						}
					}]
				});
				$("#txtHNumConvenioVCONVENIO_SIS").val(a.corRecFac);
				$("#txtHIdAnexoVCONVENIO_SIS").val(a.codRecFac);
				$("#txtHNumInscripcionVCONVENIO_SIS").val(a.numInscripcion);
				$(a.dialogo).dialog("open")
			});
			break
	}
}

function buscaEscogeComprobantePago(a) {
	var c = a.inputSerie;
	var b = a.inputNumero;
	$(c).keypress(function(d) {
		keyPressbuscaEscogeComprobantePago(d, a)
	});
	$(b).keypress(function(d) {
		keyPressbuscaEscogeComprobantePago(d, a)
	})
}

function obtenerNombreReporteComprobantePagoElect(c, b, a) {
	return "20102762925-" + c + "-" + b + "-" + a
}

function keyPressbuscaEscogeComprobantePago(c, a) {
	var b = c.charCode || c.keyCode;
	if (b == 114) {
		if ($.trim($("#dialogo-seleccionComprobantePago").html()) == "") {
			crearDiagSelSum(TIPO_DIALOGO.DIALOG_COMPROBANTE_PAGO, a)
		} else {
			$("#txtHTiposDocBCP_Sis").val(a.tiposDoc);
			$("#txtHIdInputSerieSelBCP_Sis").val(a.inputSerie);
			$("#txtHIdInputNumeroSelBCP_Sis").val(a.inputNumero);
			if (a.btn !== undefined && a.btn !== null) {
				$("#txtHIdBtnBCP_Sis").val(a.btn)
			}
			if (a.next !== undefined && a.next !== null) {
				$("#txtHIdSigBCP_Sis").val(a.next)
			}
			$("#dialogo-seleccionComprobantePago").dialog("open");
			$("#txt_serieBCP_Sis").focus();
			$("#btn_buscarComPagoBCP_Sis").click()
		}
		return false
	}
}

function buscaEscogeSuministro(b) {
	var a = b.input;
	var c = {
		17: false,
		51: false
	};
	$(a).keydown(function(e) {
		var d = e.charCode || e.keyCode;
		if (d in c) {
			c[d] = true;
			if (c[17] && c[51]) {
				c[17] = false;
				c[51] = false;
				if ($.trim($("#dialogo-seleccionSuministro").html()) == "") {
					crearDiagSelSum(TIPO_DIALOGO.DIALOG_SUMINISTRO, b)
				} else {
					cargarDialogSelSum_DIALOG_SUMINISTRO(b)
				}
				return false
			}
		}
	})
}

function cargarDialogSelSum_DIALOG_SUMINISTRO(a) {
	$("#txtHIdInputSelBSS_Sis").val(a.input);
	if (a.btn !== undefined && a.btn !== null) {
		$("#txtHIdBtnBSS_Sis").val(a.btn)
	}
	if (a.next !== undefined && a.next !== null) {
		$("#txtHIdSigBSS_Sis").val(a.next)
	}
	$("#dialogo-seleccionSuministro").dialog("open");
	if ($("#txtHIdUltimoCheckBSS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSS_Sis").val().length === 0) {
		$("#txt_numInscripcionBSS_Sis").focus()
	} else {
		$("#" + $("#txtHIdUltimoCheckBSS_Sis").val()).click()
	}
}

function busquedaAvanzadaButton(a) {
	if ($.trim($("#dialogo-seleccionSuministro").html()) == "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_SUMINISTRO, a)
	} else {
		$("#txtHIdInputSelBSS_Sis").val(a.input);
		if (a.btn !== undefined && a.btn !== null) {
			$("#txtHIdBtnBSS_Sis").val(a.btn)
		}
		if (a.next !== undefined && a.next !== null) {
			$("#txtHIdSigBSS_Sis").val(a.next)
		}
		$("#dialogo-seleccionSuministro").dialog("open");
		if ($("#txtHIdUltimoCheckBSS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSS_Sis").val().length === 0) {
			$("#txt_numInscripcionBSS_Sis").focus()
		} else {
			$("#" + $("#txtHIdUltimoCheckBSS_Sis").val()).click()
		}
	}
	return false
}

function busquedaAvanzadaDocumentoButton(a) {
	if ($.trim($("#dialogo-seleccionDocumento").html()) == "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_DOCUMENTO, a)
	} else {
		$("#txtHIdInputSelBSD_Sis").val(a.input);
		if (a.btn !== undefined && a.btn !== null) {
			$("#txtHIdBtnBSD_Sis").val(a.btn)
		}
		if (a.next !== undefined && a.next !== null) {
			$("#txtHIdSigBSD_Sis").val(a.next)
		}
		setTipoDocumentoBSD_Sis(a.tipo);
		$("#dialogo-seleccionDocumento").dialog("open");
		if ($("#txtHIdUltimoCheckBSD_Sis").val() === undefined || $("#txtHIdUltimoCheckBSD_Sis").val().length === 0) {
			$("#txt_TipoDocumentoBSD_Sis").focus()
		} else {
			$("#" + $("#txtHIdUltimoCheckBSD_Sis").val()).click()
		}
	}
	return false
}

function buscaEscogeConvenio(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionConvenio").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_CONVENIO, b)
			} else {
				$("#txtHIdInputSelBSConv_Sis").val(b.input);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSConv_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSConv_Sis").val(b.next)
				}
				$("#dialogo-seleccionConvenio").dialog("open");
				if ($("#txtHIdUltimoCheckBSConv_Sis").val() === undefined || $("#txtHIdUltimoCheckBSConv_Sis").val().length === 0) {
					$("#txt_numInscripcionBSConv_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSConv_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeOficioRespuesta(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionOficioRespuesta").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_OFICIO_RPTA, b)
			} else {
				$("#txtHIdInputSelOR_Mac").val(b.input);
				$("#txtHIdCorrZonalOR_Mac").val(b.idCorrZonal);
				$("#txtHDescZonalOR_Mac").val(b.descZonal);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnOR_Mac").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigOR_Mac").val(b.next)
				}
				$("#dialogo-seleccionOficioRespuesta").dialog("open");
				if ($("#txtHIdUltimoCheckOR_Mac").val() === undefined || $("#txtHIdUltimoCheckOR_Mac").val().length === 0) {
					$("#txt_TipoDocumentoOR_Mac").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckOR_Mac").val()).click()
				}
			}
			return false
		}
	})
}

function busquedaAvanzadaOficioRptaButton(a) {
	if ($.trim($("#dialogo-seleccionOficioRespuesta").html()) == "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_OFICIO_RPTA, a)
	} else {
		$("#txtHIdInputSelOR_Mac").val(a.input);
		$("#txtHIdCorrZonalOR_Mac").val(a.idCorrZonal);
		$("#txtHDescZonalOR_Mac").val(a.descZonal);
		if (a.btn !== undefined && a.btn !== null) {
			$("#txtHIdBtnOR_Mac").val(a.btn)
		}
		if (a.next !== undefined && a.next !== null) {
			$("#txtHIdSigOR_Mac").val(a.next)
		}
		$("#dialogo-seleccionOficioRespuesta").dialog("open");
		if ($("#txtHIdUltimoCheckOR_Mac").val() === undefined || $("#txtHIdUltimoCheckOR_Mac").val().length === 0) {
			$("#txt_TipoDocumentoOR_Mac").focus()
		} else {
			$("#" + $("#txtHIdUltimoCheckOR_Mac").val()).click()
		}
	}
	return false
}

function buscaEscogeContrato(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionContrato").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_CONTRATO, b)
			} else {
				$("#txtHIdInputSelBSC_Sis").val(b.input);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSC_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSC_Sis").val(b.next)
				}
				$("#dialogo-seleccionContrato").dialog("open");
				if ($("#txtHIdUltimoCheckBSC_Sis").val() === undefined || $("#txtHIdUltimoCheckBSC_Sis").val().length === 0) {
					$("#txt_TipoDocumentoBSC_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSC_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeDocumento(b) {
	var a = b.input;
	var c = {
		17: false,
		51: false
	};
	$(a).keydown(function(e) {
		var d = e.charCode || e.keyCode;
		if (d in c) {
			c[d] = true;
			if (c[17] && c[51]) {
				c[17] = false;
				c[51] = false;
				if ($.trim($("#dialogo-seleccionDocumento").html()) == "") {
					crearDiagSelSum(TIPO_DIALOGO.DIALOG_DOCUMENTO, b)
				} else {
					cargarDialogSelSum_DIALOG_DOCUMENTO(b)
				}
				return false
			}
		}
	})
}

function cargarDialogSelSum_DIALOG_DOCUMENTO(a) {
	$("#txtHIdInputSelBSD_Sis").val(a.input);
	if (a.btn !== undefined && a.btn !== null) {
		$("#txtHIdBtnBSD_Sis").val(a.btn)
	}
	if (a.next !== undefined && a.next !== null) {
		$("#txtHIdSigBSD_Sis").val(a.next)
	}
	setTipoDocumentoBSD_Sis(a.tipo);
	$("#dialogo-seleccionDocumento").dialog("open");
	if ($("#txtHIdUltimoCheckBSD_Sis").val() === undefined || $("#txtHIdUltimoCheckBSD_Sis").val().length === 0) {
		$("#txt_TipoDocumentoBSD_Sis").focus()
	} else {
		$("#" + $("#txtHIdUltimoCheckBSD_Sis").val()).click()
	}
}

function buscaEscogeCliente(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionCliente").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_CLIENTE, b)
			} else {
				$("#txtHIdInputSelBSCl_Sis").val(b.input);
				$("#txtHIdInputTipDocSelBSCl_Sis").val(b.idTipoDoc);
				$("#txtHIdInputDescTipDocSelBSCl_Sis").val(b.descTipoDoc);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSCl_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSCl_Sis").val(b.next)
				}
				$("#dialogo-seleccionCliente").dialog("open");
				if ($("#txtHIdUltimoCheckBSCl_Sis").val() === undefined || $("#txtHIdUltimoCheckBSCl_Sis").val().length === 0) {
					$("#txt_NombreClienteBSD_Cat").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSCl_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeReciboFacturacion(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionReciboFacturacion").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_RECIBO_FACTURACION, b)
			} else {
				$("#txtHIdInputSelBSRF_Sis").val(b.input);
				$("#txtHSerieRecFacBSRF_Sis").val(b.serieRecFac);
				$("#txtHNumeroRecFacBSRF_Sis").val(b.numeroRecFac);
				$("#txtHVerificacionRecFacBSRF_Sis").val(b.verificacionRecFac);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSRF_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSRF_Sis").val(b.next)
				}
				$("#dialogo-seleccionReciboFacturacion").dialog("open");
				if ($("#txtHIdUltimoCheckBSRF_Sis").val() === undefined || $("#txtHIdUltimoCheckBSRF_Sis").val().length === 0) {
					$("#txt_numInscripcionBSRF_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSRF_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeReciboColateral(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionReciboColateral").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_RECIBO_COLATERAL, b)
			} else {
				$("#txtHIdInputSelBSRC_Sis").val(b.input);
				$("#txtHSerieRecColBSRC_Sis").val(b.serieRecCol);
				$("#txtHNumeroRecColBSRC_Sis").val(b.numeroRecCol);
				$("#txtHVerificacionRecColBSRC_Sis").val(b.verificacionRecCol);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSRC_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSRC_Sis").val(b.next)
				}
				$("#dialogo-seleccionReciboColateral").dialog("open");
				if ($("#txtHIdUltimoCheckBSRC_Sis").val() === undefined || $("#txtHIdUltimoCheckBSRC_Sis").val().length === 0) {
					$("#txt_numSolicitudBSRC_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSRC_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeNotaPago(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionNotaPago").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_NOTA_PAGO, b)
			} else {
				$("#txtHIdInputSelBSNP_Sis").val(b.input);
				$("#txtHSerieNotPagBSNP_Sis").val(b.serieNotPag);
				$("#txtHNumeroNotPagBSNP_Sis").val(b.numeroNotPag);
				$("#txtHVerificacionNotPagBSNP_Sis").val(b.verificacionNotPag);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSNP_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSNP_Sis").val(b.next)
				}
				$("#dialogo-seleccionNotaPago").dialog("open");
				if ($("#txtHIdUltimoCheckBSNP_Sis").val() === undefined || $("#txtHIdUltimoCheckBSNP_Sis").val().length === 0) {
					$("#txt_numSolicitudBSNP_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSNP_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeBaseEnVenta(b) {
	var a = b.input;
	var c = "#dialogo-seleccionBaseEnVenta";
	$(a).keypress(function(e) {
		var d = e.charCode || e.keyCode;
		if (d == 114) {
			if ($.trim($("#dialogo-seleccionBaseEnVenta").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_BASE_EN_VENTA, b)
			} else {
				$("#txtHIdInputSelBSNP_Sis").val(b.input);
				$("#txtHSerieNotPagBSNP_Sis").val(b.serieNotPag);
				$("#txtHNumeroNotPagBSNP_Sis").val(b.numeroNotPag);
				$("#txtHVerificacionNotPagBSNP_Sis").val(b.verificacionNotPag);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSNP_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSNP_Sis").val(b.next)
				}
				$("#dialogo-seleccionBaseEnVenta").dialog("open");
				if ($("#txtHIdUltimoCheckBSNP_Sis").val() === undefined || $("#txtHIdUltimoCheckBSNP_Sis").val().length === 0) {
					$("#txt_numSolicitudBSNP_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSNP_Sis").val()).click()
				}
			}
			return false
		}
	});
	crearDiagSelSum(TIPO_DIALOGO.DIALOG_BASE_EN_VENTA, b);
	$(c).dialog("open")
}

function buscaEscogeAccionConImpedimentoSuministro(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			if ($.trim($("#dialogo-seleccionAccionConImpedimetoSuministro").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_ACCION_CON_IMPEDIMENTO_SUMINISTRO, b)
			} else {
				$("#txtHIdInputSelBSAIS_Sis").val(b.input);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSAIS_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSAIS_Sis").val(b.next)
				}
				$("#dialogo-seleccionAccionConImpedimetoSuministro").dialog("open");
				if ($("#txtHIdUltimoCheckBSAIS_Sis").val() === undefined || $("#txtHIdUltimoCheckBSAIS_Sis").val().length === 0) {
					$("#txt_numInscripcionBSAIS_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSAIS_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function buscaEscogeGestionCobranza(b) {
	var a = b.input;
	$(a).keypress(function(d) {
		var c = d.charCode || d.keyCode;
		if (c == 114) {
			console.log("comp.input: " + b.input);
			console.log("comp.btn: " + b.btn);
			if ($.trim($("#dialogo-seleccionGestionCobranza").html()) == "") {
				crearDiagSelSum(TIPO_DIALOGO.DIALOG_GESTION_COBRANZA, b)
			} else {
				$("#txtHIdInputSelBSGC_Sis").val(b.input);
				if (b.btn !== undefined && b.btn !== null) {
					$("#txtHIdBtnBSGC_Sis").val(b.btn)
				}
				if (b.next !== undefined && b.next !== null) {
					$("#txtHIdSigBSGC_Sis").val(b.next)
				}
				$("#dialogo-seleccionGestionCobranza").dialog("open");
				if ($("#txtHIdUltimoCheckBSGC_Sis").val() === undefined || $("#txtHIdUltimoCheckBSGC_Sis").val().length === 0) {
					$("#txtIdProvinciaBSGC_Sis").focus()
				} else {
					$("#" + $("#txtHIdUltimoCheckBSGC_Sis").val()).click()
				}
			}
			return false
		}
	})
}

function abrirVisorNota(a) {
	a.dialogo = "#dialogo-visorNota";
	if ($.trim($(a.dialogo).html()) === "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_NOTA, a)
	} else {
		$("#txtHCorRecFacVNOTA_Sis").val(a.corRecFac);
		$("#txtHCodRecFacVNOTA_Sis").val(a.codRecFac);
		$("#txtHNumInscripcionVNOTA_Sis").val(a.numInscripcion);
		$(a.dialogo).dialog("open")
	}
	return false
}

function abrirVisorReciboFacturacion(a) {
	a.dialogo = "#dialogo-visorReciboFacturacion";
	if ($.trim($(a.dialogo).html()) === "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_RECIBO_FACTURACION, a)
	} else {
		$("#txtHCorRecFacVRF_Sis").val(a.corRecFac);
		$("#txtHCodRecFacVRF_Sis").val(a.codRecFac);
		$("#txtHNumInscripcionVRF_Sis").val(a.numInscripcion);
		$(a.dialogo).dialog("open")
	}
	return false
}

function abrirVisorNotaCobranza(a) {
	a.dialogo = "#dialogo-visorNotaCobranza";
	if ($.trim($(a.dialogo).html()) === "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_NOTA_COBRANZA, a)
	} else {
		$("#txtHCorRecFacVNOTACOBRANZA_Sis").val(a.corRecFac);
		$("#txtHCodRecFacVNOTACOBRANZA_Sis").val(a.codRecFac);
		$("#txtHNumInscripcionVNOTACOBRANZA_Sis").val(a.numInscripcion);
		$(a.dialogo).dialog("open")
	}
	return false
}

function abrirVisorConvenio(a) {
	a.dialogo = "#dialogo-visorConvenio";
	if ($.trim($(a.dialogo).html()) === "") {
		crearDiagSelSum(TIPO_DIALOGO.DIALOG_VISOR_CONVENIO, a)
	} else {
		$("#txtHNumConvenioVCONVENIO_SIS").val(a.corRecFac);
		$("#txtHIdAnexoVCONVENIO_SIS").val(a.codRecFac);
		$("#txtHNumInscripcionVCONVENIO_SIS").val(a.numInscripcion);
		$(a.dialogo).dialog("open")
	}
	return false
}

function serializeParametrosRequest(a) {
	var d = [];
	var c = {};
	if (a !== null || a !== undefined || a.length !== 0) {
		for (var b in a) {
			if (a[b].id !== null || a[b].id !== undefined) {
				c = {
					key: a[b].key,
					value: getValToRequest(a[b]),
					tipoDato: a[b].tipoDato
				};
				d.push(c)
			}
		}
	}
	return JSON.stringify(d)
}

function getValToRequest(a) {
	var b = null;
	if (a.tipoComp === undefined || a.tipoComp === null) {
		if (a.tipoDato === TIPO_DATO.STRING) {
			if ($(a.id).val() !== undefined && $(a.id).val() !== null && $(a.id).val().length > 0) {
				return b = $(a.id).val()
			}
		} else {
			return b = $(a.id).val()
		}
	} else {
		if (a.tipoDato === TIPO_DATO.BOOLEAN) {
			return b = $(a.id).is(":checked")
		} else {
			return b = $(a.id).val()
		}
	}
	return b
}

function asignarTAM_SegunCategoria(d, b) {
	var a = b;
	for (var c in d) {
		switch (d[c].id) {
			case CATEGORIA.DOMESTICA_1:
			case CATEGORIA.DOMESTICA_2:
			case CATEGORIA.SOCIAL:
				a = "0.00";
				break
		}
	}
	return a
}

function fn_alertaSesionTerminar(b) {
	console.log("fn_alertaSesionTerminar" + b);
	var e = "divsesale",
		d = "<div id=" + e + "></div>";
	if ($("#" + e).length === 0) {
		var a = 60;
		var c;
		Modal.open({
			width: "300px",
			height: "80px",
			hideclose: true,
			title: "<b>&iexcl; ALERTA DE CIERRE DE SESION &#33;</b>",
			content: '<div id="dmodal"><center><div id="dmensc">La sesion terminara en ' + a-- + ' segundos</div><div><p><button id="btnMS" onclick="fn_revalidate()">Mantener Sesion</button></p></center></div></div>',
			openCallback: function() {
				$(d).appendTo("body");
				c = setInterval(function() {
					try {
						Modal.center({});
						document.getElementById("dmensc").innerHTML = "La sesion terminara en " + a-- + " segundos";
						document.getElementById("modal-header").className = "blink"
					} catch (f) {}
					if (a === 0) {
						clearInterval(c);
						Modal.close();
						fn_bye()
					}
				}, 1000)
			},
			closeCallback: function() {
				console.log("Invocada funcion de cierre modal");
				clearInterval(c);
				$("#" + e).remove()
			},
			lock: true,
			hideclose: true
		})
	}
}

function fn_alertaProblemaConectividad(b) {
	if ($("#div_cierre_sesion").html() != "salir_enlace") {
		console.log("fn_alertaProblemaConectividad" + b);
		var e = "divproblemaconectividad",
			d = "<div id=" + e + "></div>";
		if ($("#" + e).length === 0) {
			var a = 60;
			var c;
			Modal.open({
				width: "300px",
				height: "80px",
				hideclose: true,
				title: "<b>&iexcl; PROBLEMA DE CONECTIVIDAD DETECTADO &#33;</b>",
				content: '<div id="dmodal"><center><div id="dmensc">Existe un problema con la conectividad o su acceso a Internet</div><div><p><button onclick="fn_bye();">Aceptar</button></p></center></div></div>',
				openCallback: function() {
					$(d).appendTo("body")
				},
				closeCallback: function() {
					$("#" + e).remove()
				},
				lock: true,
				hideclose: true
			})
		}
	}
}

function fn_revalidate() {
	Modal.close();
	$.ajax({
		url: "seguridadComercial/revalidarsesion.htm",
		type: "POST",
		success: function(a) {
			console.log(a)
		}
	})
}

function fn_bye() {
	window.onbeforeunload = null;
	window.location = "login.htm"
}

function imprimirTicketSegundaVersion(a, b) {
	console.log("imprimirTicket");
	ajaxGeneralMejorado(["", ""], null, null, "servicioWeb/imprimirTicket/" + a + ".htm", null, function() {}, function(c, d) {
		ejecutarSuccessDefaultMejorado(d, c, function(e, f) {
			console.log("EXITO: " + e)
		}, function(e, f) {
			console.log("FRACASO: " + e);
			imprimirTicketPrimeraVersion(a, b)
		}, function(e) {
			console.log("EXCEPCION: " + e);
			imprimirTicketPrimeraVersion(a, b)
		})
	})
}

function imprimirTicket(a, b) {
	$.get("reportes/ticket.htm?idCorrTicket=" + a + "&duplicado=" + b, function(d) {
		var c = document.getElementById("imprenta").imprimir2(corrigeFormatoTicket(d));
		if (c == "NOPE") {
			$("#dialog-sisgeco-ticketera-mensaje").text("No se ha podido Imprimir");
			crearDialogInformacion("#dialog-sisgeco-ticketera", null, 300, 200, "Cerrar", "Sisgeco");
			$("#dialog-sisgeco-ticketera").dialog("open")
		} else {
			if (c == "IMPOK") {
				console.log("Impresion Satisfactoria")
			} else {
				$("#dialog-sisgeco-ticketera-mensaje").text(c);
				crearDialogInformacion("#dialog-sisgeco-ticketera", null, 300, 200, "Cerrar", "Sisgeco");
				$("#dialog-sisgeco-ticketera").dialog("open")
			}
		}
	})
}

function corrigeFormatoTicket(e) {
	var d = $("<div/>").html(e).text().trim(),
		c, b;
	var j = d.split("\n"),
		h = "";
	var g = "";
	for (var f in j) {
		if ($.trim(j[f]) != "") {
			h = $.trim(j[f]);
			if (f >= 0 && f <= 4 || f == 12) {
				h = (function k(s, o) {
					var q = "",
						r = "";
					for (var m = 0; m < o; m++) {
						r += " "
					}
					var l = (r.length - s.length) / 2;
					for (var p = 0, n = 0; p < r.length; p++) {
						if (p >= l && p < (l + s.length)) {
							q += s.charAt(n++)
						} else {
							q += r.charAt(p)
						}
					}
					return q
				}(h, 39))
			} else {
				if (f == 14) {
					c = h.substring(0, 27);
					b = $.trim(h.substring(27, 40));
					b = (function a(s, o) {
						var q = "";
						var r = "";
						for (var m = 0; m < o; m++) {
							r += " "
						}
						var l = r.length - s.length;
						for (var p = 0, n = 0; p < r.length; p++) {
							if (p >= l && p < (l + s.length)) {
								q += s.charAt(n++)
							} else {
								q += r.charAt(p)
							}
						}
						return q
					}(b, 12));
					h = c + b
				}
			}
			h = h.substring(0, 39) + "\n";
			g = g + h
		}
	}
	g = g + "\n \n \n \n \n \n \n \n \n";
	return g
}

function contenidoMixtoParaNota(c) {
	var d = false;
	var b = false;
	var e = 0;
	for (var a in c) {
		if (c[a].numServicio != P_IGV && c[a].numServicio != P_RED && c[a].numServicio != P_TOT && c[a].numServicio != P_DIF) {
			e = c[a].monto - c[a].nuevoMonto;
			if (e < 0) {
				d = true
			}
			if (e > 0) {
				b = true
			}
		}
	}
	if (d && b) {
		return true
	} else {
		return false
	}
}

function esConceptoParaRefacturar(c) {
	var a = [];
	a.push(CONCEPTOS.CUOTA_CONVENIO);
	a.push(CONCEPTOS.FONAVI);
	a.push(CONCEPTOS.REDONDEO);
	a.push(CONCEPTOS.IGV);
	a.push(CONCEPTOS.TOTAL);
	a.push(CONCEPTOS.DIFERENCIA);
	a.push(CONCEPTOS.CUOTA_FRACCIONAMIENTO);
	a.push(CONCEPTOS.DESCUENTOS_POR_MORA_CALCULADA);
	a.push(CONCEPTOS.DESCUENTOS_POR_MORA_INCLUIDA);
	a.push(CONCEPTOS.INTERES_POR_MORA_CALCULADA);
	a.push(CONCEPTOS.INTERES_POR_MORA_INCLUIDA);
	for (var b in a) {
		if (a[b].toString() === c.toString()) {
			return false
		}
	}
	return true
}

function esServicioParaRoturaPavimento(a) {
	var b = [];
	b.push(SERVICIOS.ROTURA_REPOSICON_PAVIMENTO_ASFALTICO);
	b.push(SERVICIOS.ROTURA_REPOSICON_PAVIMENTO_CONCRETO);
	b.push(SERVICIOS.ROTURA_REPOSICON_PAVIMENTO_MIXTO_ASFALTO_CONCRETO);
	b.push(SERVICIOS.ROTURA_REPOSICON_VEREDAS_CONCRETO);
	b.push(SERVICIOS.ROTURA_REPOSICON_SARDINEL);
	b.push(SERVICIOS.ROTURA_PAVIMENTO_ASFALTICO);
	b.push(SERVICIOS.ROTURA_PAVIMENTO_CONCRETO);
	b.push(SERVICIOS.ROTURA_PAVIMENTO_MIXTO_ASFALTO_CONCRETO);
	b.push(SERVICIOS.ROTURA_VEREDAS_CONCRETO);
	b.push(SERVICIOS.ROTURA_SARDINEL);
	for (var c in b) {
		if (b[c].toString() === a.toString()) {
			return true
		}
	}
	return false
}

function cambiarComillaSimple(a) {
	$(a).on("keydown", function(b) {
		if (b.keyCode == 222) {
			b.keyCode = 65;
			b.charCode = 0;
			b.preventDefault();
			$(a).val($(a).val() + "\xB4")
		}
	})
}

function mostrarComplementariosAlPagar(g, j) {
	var h = j.clDivComplemento;
	var i = j.idTdComplemento;
	var k = j.idDivComplTarjeta;
	var b = j.idDivComplCheque;
	var a = j.idDivComplTransferencia;
	var f = j.idTxtNumOperacion;
	var d = j.idTxtCodCheque;
	var m = j.idTxtCodTransferencia;
	var c = j.idDivDialogPagoMixto;
	var e = j.idDivComplPagoMixto;
	var l = j.idTxtImporteEntregado;
	$(h).hide();
	$(i + " input[type=text]").val("");
	adco(l, true);
	radco(l, false);
	$(l).val("");
	$(l).blur();
	switch (g) {
		case TIPO_PAGO_RECIBO.TARJETA_VISA:
		case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
			$(k).show();
			$(f).focus();
			break;
		case TIPO_PAGO_RECIBO.CHEQUE:
			$(b).show();
			$(d).focus();
			break;
		case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
			$(a).show();
			$(m).focus();
			break;
		case TIPO_PAGO_RECIBO.PAGO_MIXTO:
			$(c).dialog("open");
			$(e).show();
			break
	}
}

function addComponentesComplementariosAlPagar(d, i, a) {
	var e = i.idTxtTipoPago;
	var f = i.idTxtNumOperacion;
	var c = i.idTxtCodCheque;
	var k = i.idTxtCodTransferencia;
	var j = i.idTxtImporteEntregado;
	var g = $(e).val();
	switch (g) {
		case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
		case TIPO_PAGO_RECIBO.TARJETA_VISA:
			d.push({
				id: f,
				descripcion: "N\xDAMERO_DE_OPERACI\xD3N_POS"
			});
			break;
		case TIPO_PAGO_RECIBO.CHEQUE:
			d.push({
				id: c,
				descripcion: "C\xD3DIGO_CHEQUE"
			});
			break;
		case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
			d.push({
				id: k,
				descripcion: "C\xD3DIGO_TRANSFERENCIA"
			});
			break;
		case TIPO_PAGO_RECIBO.PAGO_MIXTO:
			d.push({
				id: j,
				descripcion: "REVISE_EL_MONTO_DEL_PAGO_MIXTO"
			});
			break
	}
	if (a !== undefined) {
		if (a) {
			var h = i.chkRegularizarPago;
			var b = i.idTxtDNIRecaudador;
			if (valch(h)) {
				d.push({
					id: b,
					descripcion: "RECAUDADOR_ELECTRONICO"
				})
			}
		}
	}
}

function getDatosComponentesComplementariosAlPagar(n) {
	var f = n.idTxtTipoPago;
	var h = n.idTxtTotalPagar;
	var a = n.idTxtMontoRedondeo;
	var l = n.idTxtMontoEntregado;
	var b = n.idLblMontoVuelto;
	var g = n.idTxtNumOperacion;
	var e = n.idTxtCodCheque;
	var p = n.idTxtCodTransferencia;
	var o = n.idChkRegularizarPago;
	var c = n.idTxtDniRecaudador;
	var m = n.idTxtMotivoRegularizacion;
	var j = n.idTablaPagoMixto;
	var k = $.trim($(f).val());
	var d = n.cantidadDocumentosPago;
	var i = {
		idTipoPagoT: k,
		totalAPagar: $.trim($(h).val()),
		montoRedondeo: $.trim($(a).val()),
		numOperacionPos: $.trim($(g).val()),
		montoEntregado: $.trim($(l).val()),
		montoVuelto: $.trim($(b).html()),
		codCheque: k === TIPO_PAGO_RECIBO.CHEQUE ? $.trim($(e).val()) : $.trim($(p).val()),
		listaDetallesRecaudacion: obtenerDetallesPagoMixto(j),
		idMedioPagoT: MEDIO_PAGO.VENTANILLA,
		cantidadDocumentosPago: d,
		flagRegularizarPago: valch(o),
		dniRecaudador: $.trim($(c).val()),
		motivoRegularizacion: $.trim($(m).val())
	};
	return i
}

function crearDialogPagoMixto(c, d, b, a) {
	crearDialog({
		div: c,
		escape: true,
		titulo: "PAGO MIXTO",
		ancho: 600,
		alto: 300,
		funcionOpen: null,
		mostrarBotonClose: true,
		botones: [{
			text: "ACEPTAR",
			click: function() {
				if (hayComponentesObligatoriosVaciosPagoMixto(d)) {
					setMensaje(a, "FALTA INGRESAR DETALLE PARA ALGUNOS TIPOS DE PAGO CUYO MONTO INGRESADO ES MAYOR A CERO", MSG.FRACASO)
				} else {
					confirmarTotalPagoMixto(c, d, b, a)
				}
			}
		}, {
			text: "CERRAR",
			click: function() {
				$(this).dialog("close")
			}
		}]
	})
}

function crearTablaListaPagoMixto(d, c) {
	var b;
	var a;
	$(d).jqGrid({
		datatype: "local",
		data: c,
		height: "auto",
		width: 550,
		colNames: ["Id", "Id Tipo", "Tipo Pago", "Monto", "", "Detalle", "Opcion"],
		colModel: [{
			name: "id",
			index: "id",
			key: true,
			hidden: true
		}, {
			name: "idTipoPago",
			index: "idTipoPago",
			width: 2,
			align: "center",
			sortable: false
		}, {
			name: "descTipoPago",
			index: "descTipoPago",
			width: 9,
			align: "center",
			sortable: false
		}, {
			name: "monto",
			index: "monto",
			width: 5,
			align: "right",
			formatter: "number",
			sortable: false,
			editable: true,
			editoptions: {
				dataEvents: [{
					type: "keydown",
					fn: function(g) {
						var f = permiteOnkeyDown(g, "num");
						if (f && (g.keyCode ? g.keyCode : g.which) === 13) {
							if (a === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
								$(d).saveRow(b, true, "clientArray")
							} else {
								$("#" + b + "_detalle").focus()
							}
							actualizarTotalPagoMixto(d);
							return false
						}
						return f
					}
				}, {
					type: "blur",
					fn: function(f) {
						if (a === TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
							$(d).saveRow(b, true, "clientArray");
							actualizarTotalPagoMixto(d)
						} else {
							$("#" + b + "_detalle").focus()
						}
					}
				}]
			}
		}, {
			name: "label",
			index: "label",
			width: 5,
			align: "right",
			sortable: false
		}, {
			name: "detalle",
			index: "detalle",
			width: 5,
			align: "center",
			sortable: false,
			classes: "textUpper",
			editable: true,
			editoptions: {
				dataEvents: [{
					type: "keydown",
					fn: function(h) {
						var f = "num_car";
						if (a === TIPO_PAGO_RECIBO.TARJETA_VISA || a === TIPO_PAGO_RECIBO.TARJETA_MASTERCARD) {
							f = "num"
						}
						var g = permiteOnkeyDown(h, f);
						if (g && (h.keyCode ? h.keyCode : h.which) === 13) {
							$(d).saveRow(b, true, "clientArray");
							actualizarTotalPagoMixto(d)
						}
						return g
					}
				}, {
					type: "blur",
					fn: function(f) {
						$(d).saveRow(b, true, "clientArray");
						actualizarTotalPagoMixto(d)
					}
				}, {
					type: "keyup",
					fn: function(f) {
						if (a === TIPO_PAGO_RECIBO.CHEQUE) {
							verificarExpresionOnKeyUp("#" + b + "_detalle", "^((C)|(CH)|(CH)\\d{1,6})$")
						} else {
							if (a === TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA) {
								verificarExpresionOnKeyUp("#" + b + "_detalle", "^((T)|(TR)|(TR)\\d{1,6})$")
							}
						}
					}
				}]
			}
		}, {
			name: "opcion",
			index: "opcion",
			width: 2,
			align: "center",
			sortable: false
		}],
		viewrecords: true,
		hidegrid: false,
		caption: "TIPOS DE PAGO",
		onSelectRow: function(g, f, h) {
			if (f && g !== P_TOT.toString()) {
				$(d).saveRow(b, true, "clientArray");
				$(d).editRow(g, true);
				b = g;
				a = $(d).getCell(g, "idTipoPago")
			}
		},
		afterInsertRow: function(f, h, g) {
			if (f === P_TOT) {
				var e = "rgb(119,187,255)";
				$(d).setCell(f, "idTipoPago", h.idTipoPago, {
					background: e,
					"font-weight": "bold",
					"font-size": "12px"
				});
				$(d).setCell(f, "descTipoPago", h.descTipoPago, {
					background: e,
					"font-weight": "bold",
					"font-size": "12px"
				});
				$(d).setCell(f, "monto", h.monto, {
					background: e,
					"font-weight": "bold",
					"font-size": "12px"
				});
				$(d).setCell(f, "label", h.label, {
					background: e,
					"font-weight": "bold",
					"font-size": "12px"
				});
				$(d).setCell(f, "detalle", h.detalle, {
					background: e,
					"font-weight": "bold",
					"font-size": "12px"
				})
			}
		},
		gridComplete: function() {
			$(".btnPagoMixto").button()
		},
		sortname: "id"
	})
}

function obtenerListaTipoPagosPagoMixto(f) {
	var g = [];
	var b;
	var d;
	var a;
	for (var e in f) {
		b = f[e];
		switch (b.id.toString()) {
			case TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO:
				d = "";
				break;
			case TIPO_PAGO_RECIBO.CHEQUE:
				d = "<b>Cod. Cheque</b>";
				break;
			case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
				d = "<b>Cod. Transferencia</b>";
				break;
			case TIPO_PAGO_RECIBO.TARJETA_VISA:
			case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
				d = "<b>Num. Operaci\xF3n</b>";
				break
		}
		if (b.id.toString() !== TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO) {
			a = '<button class="btnPagoMixto" onclick="agregarTipoPagoPM(' + b.id + ', this);" title="Clic para agregar" ><img src=\u0027imagenes/agregar.png\u0027/ width=\u002714px\u0027 height=\u002714px\u0027 ></button>'
		}
		var c = "00" + b.id + "0";
		g.push({
			id: c.substr(c.length - 3, c.length),
			idTipoPago: b.id,
			descTipoPago: b.descripcion,
			label: d,
			monto: 0,
			opcion: a
		})
	}
	g.push({
		id: P_TOT,
		idTipoPago: "",
		descTipoPago: "TOTAL PAGO MIXTO",
		monto: 0,
		opcion: ""
	});
	return g
}

function agregarTipoPagoPM(g, b) {
	var f = b.parentElement.parentElement.parentElement.parentElement.id;
	var h = $("#" + f).getGridParam("data");
	var a = 0;
	for (var e in h) {
		if (h[e].idTipoPago == g) {
			a++
		}
	}
	if (a >= 10) {
		console.log("HA EXCEDIDO EL LIMITE(10)")
	} else {
		var k = new Object();
		var c;
		var j;
		var d;
		switch (g.toString()) {
			case TIPO_PAGO_RECIBO.CHEQUE:
				c = "CHEQUE";
				j = "<b>Cod. Cheque</b>";
				d = ("0" + g) + a;
				break;
			case TIPO_PAGO_RECIBO.TRANSFERENCIA_ELECTRONICA:
				j = "<b>Cod. Transferencia</b>";
				c = "TRANFERENCIA ELECTRONICA";
				d = ("0" + g) + a;
				break;
			case TIPO_PAGO_RECIBO.TARJETA_VISA:
				j = "<b>Num. Operaci\xF3n</b>";
				c = "TARJETA VISA";
				d = ("" + g) + a;
				break;
			case TIPO_PAGO_RECIBO.TARJETA_MASTERCARD:
				j = "<b>Num. Operaci\xF3n</b>";
				c = "TARJETA MASTERCARD";
				d = ("" + g) + a;
				break
		}
		k.id = d;
		k.idTipoPago = g;
		k.descTipoPago = c;
		k.label = j;
		k.monto = 0;
		h.push(k);
		k.opcion = '<button class="btnPagoMixto" onclick="eliminarTipoPagoPM(\'' + k.id + '\', this);" title="Clic para eliminar" ><img src=\u0027imagenes/delete_icon.png\u0027/ width=\u002714px\u0027 height=\u002714px\u0027 ></button>';
		$("#" + f).setDataJQrid(h);
		$("#" + f).trigger("reloadGrid");
		$(".btnPagoMixto").button()
	}
}

function eliminarTipoPagoPM(c, a) {
	var b = a.parentElement.parentElement.parentElement.parentElement.id;
	$("#" + b).jqGrid("delRowData", c);
	actualizarTotalPagoMixto("#" + b);
	$(".btnPagoMixto").button()
}

function actualizarTotalPagoMixto(c) {
	var e = $(c).getGridParam("data");
	var d = 0;
	var a;
	for (var b in e) {
		a = e[b];
		if (a.id.toString() !== P_TOT.toString()) {
			d += Number(a.monto)
		}
	}
	$(c).setCell(P_TOT, "monto", d)
}

function hayComponentesObligatoriosVaciosPagoMixto(c) {
	var d = $(c).getGridParam("data");
	var a;
	for (var b in d) {
		a = d[b];
		if (a.id !== P_TOT && a.idTipoPago.toString() !== TIPO_PAGO_RECIBO.DINERO_EN_EFECTIVO && a.monto > 0 && !isNotVacio(a.detalle)) {
			return true
		}
	}
	return false
}

function confirmarTotalPagoMixto(d, c, b, a) {
	var e = Number($(c).getRowData(P_TOT).monto);
	if (e > 0) {
		$(b).val(e.toFixed(2));
		$(b).blur();
		adco(b, false);
		radco(b, true);
		$(d).dialog("close")
	} else {
		setMensaje(a, "EL TOTAL DEL PAGO MIXTO DEBE SER MAYOR A CERO", MSG.FRACASO)
	}
}

function obtenerDetallesPagoMixto(d) {
	var e = $(d).getGridParam("data");
	var a;
	var b = [];
	for (var c in e) {
		a = e[c];
		if (a.id !== P_TOT && a.monto > 0) {
			b.push({
				idTipoPago: a.idTipoPago,
				monto: a.monto.toString(),
				detalle: a.detalle
			})
		}
	}
	return b
}

function limpiarComponentesPagoMixto(c, a) {
	var d = $(c).getGridParam("data");
	d.splice(6, (d.length - 1));
	for (var b in d) {
		d[b].monto = 0;
		d[b].detalle = ""
	}
	$(c).jqGrid("setGridParam", {
		data: d
	});
	$(c).trigger("reloadGrid");
	setMensaje(a, "INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO", MSG.INFO)
}

function cambiarTitle(f, b, e, d, a) {
	for (var c = 0; c < f.length; c++) {
		$("#" + b + "").setCell(f[c][e], d, f[c][d], null, {
			title: "" + f[c][a]
		})
	}
}

function setToolTipTabla(a, e) {
	var c = $("#" + a).jqGrid("getDataIDs");
	for (var b = 0; b < c.length; b++) {
		var f = c[b];
		var d = $("#" + a).jqGrid("getRowData", f);
		$("#" + f, $("#" + a)[0]).attr("title", e)
	}
}

function buscarDescripcionDeListaById(c, d) {
	var a = "";
	if (c != null && c != "" && c != undefined && d != null && d != "" && d != undefined) {
		for (var b = 0; b < c.length; b++) {
			if (Number(c[b].id) == Number($.trim(d))) {
				a = c[b].descripcion
			}
		}
	}
	return a
}

function buscarIdDeListaByDescripcion(d, b) {
	var a = "";
	if (d != null && d != "" && d != undefined && b != null && b != "" && b != undefined) {
		for (var c = 0; c < d.length; c++) {
			if (d[c].descripcion == b) {
				a = d[c].id;
				break
			}
		}
	}
	return a
}

function quitarElementosDeListaById(c, e) {
	var d = c.slice(0);
	for (var a = 0; a < e.length; a++) {
		for (var b = 0; b < d.length; b++) {
			if (d[b].id == e[a]) {
				d.splice(b, 1)
			}
		}
	}
	return d
}

function convertirDiasACodigoFrecuencia(b) {
	var a = -1;
	if (b != "" && b != null && b != undefined) {
		switch ($.trim(b)) {
			case "1":
				a = 1;
				break;
			case "7":
				a = 2;
				break;
			case "15":
				a = 3;
				break;
			case "30":
				a = 4;
				break;
			case "60":
				a = 5;
				break;
			case "90":
				a = 6;
				break;
			case "180":
				a = 7;
				break;
			case "365":
				a = 8;
				break;
			default:
				a = -1;
				break
		}
	}
	return a
}

function recortarTexto(a, b) {
	if (a.length <= b) {
		return a
	} else {
		return a.substring(0, b) + "..."
	}
}

function calcularCantidadDias(c, e) {
	var b = c.split("/");
	var a = e.split("/");
	var g = Date.UTC(b[2], b[1] - 1, b[0]);
	var d = Date.UTC(a[2], a[1] - 1, a[0]);
	var f = d - g;
	var h = Math.floor(f / (1000 * 60 * 60 * 24));
	return h
}

function campoTieneLongitudCorrectaCampo(a) {
	var b = $(a).attr("maxlength");
	return ($(a).val().length.toString() === b)
}

function cerrarDialogNotificacion(a) {
	$(a).parent().parent().dialog("destroy").remove()
}

function cargarNotificacionesSISGECO() {
	var a = new Object();
	ajaxGeneral("buscarNotificacionesSisgeco.htm", a, function() {
		$("#div-notificaciones").html("")
	}, function(b) {
		ejecutarSuccessDefault(b, function(k, g) {
			var c = JSON.parse(g);
			var f = 0;
			for (var e in c) {
				$("#div-notificaciones").append("<div id='div_notificacion_" + e + "' title='NOTIFICACI&Oacute;N SISGECO' class='notificacion'><p><strong>" + c[e].titulo + "</strong> | " + c[e].descripcion + "<br><center><button class='btnNotificacionSisgeco' onclick='cerrarDialogNotificacion(this);' >ACEPTAR</button></center></p></div>");
				$("#div_notificacion_" + e).dialog({
					position: "right bottom",
					height: 132,
					width: 270,
					hide: "clip",
					close: function() {
						$(this).dialog("destroy").remove()
					}
				})
			}
			var d = 140;
			for (var e in c) {
				var j = $("#div_notificacion_" + e).parent().position().top;
				if (j - f > 0) {
					$("#div_notificacion_" + e).parent().css({
						top: j - f,
						left: $("#div_notificacion_" + e).parent().position().left,
						position: "absolute",
						display: "none"
					});
					$("#div_notificacion_" + e).parent().fadeIn("slow")
				} else {
					$("#div_notificacion_" + e).parent().css({
						top: j + d,
						left: $("#div_notificacion_" + e).parent().position().left,
						position: "absolute",
						display: "none"
					});
					$("#div_notificacion_" + e).parent().fadeIn("slow");
					d = d + 140
				}
				f = f + 140
			}
			$(".btnNotificacionSisgeco").button();
			estilizaBoton(".btnNotificacionSisgeco", BTN.ACEPTAR)
		}, function(c) {}, function(c) {})
	}, function() {}, function() {})
}

function crearTablaTipoPavimento(d) {
	var b = ["Tipo de pavimento", "M2", "Tipo de pavimento", "M2"];
	var a = [{
		name: "tipoPavimentoAgua",
		index: "tipoPavimentoAgua",
		width: 6,
		sortable: false,
		align: "center"
	}, {
		name: "m2agua",
		index: "m2agua",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "tipoPavimentoDesague",
		index: "tipoPavimentoDesague",
		width: 6,
		sortable: false,
		align: "center"
	}, {
		name: "m2desague",
		index: "m2desague",
		sortable: false,
		width: 1,
		align: "center"
	}];
	tableToGrid(d, {
		colNames: b,
		colModel: a,
		width: 500,
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 10,
		viewrecords: true,
		viewGrid: true,
		hidegrid: false
	});
	insertarColumnaGrupoHeader(d, creaArrayGroupHeader(["tipoPavimentoAgua", 2, "AGUA POTABLE"]));
	insertarColumnaGrupoHeader(d, creaArrayGroupHeader(["tipoPavimentoDesague", 2, "ALCANTARILLADO"]))
}

function crearTablaTipoTerreno(d) {
	var b = ["Tipo de Terreno", "l(m)", "a(m)", "h(m)", "Tipo de Terreno", "l(m)", "a(m)", "h(m)"];
	var a = [{
		name: "tipoTerrenoAgua",
		index: "tipoTerrenoAgua",
		width: 3,
		sortable: false,
		align: "center"
	}, {
		name: "l(m)agua",
		index: "l(m)agua",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "a(m)agua",
		index: "a(m)agua",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "h(m)agua",
		index: "h(m)agua",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "tipoTerrenoDesague",
		index: "tipoTerrenoAgua",
		width: 3,
		sortable: false,
		align: "center"
	}, {
		name: "l(m)desague",
		index: "l(m)desague",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "a(m)desague",
		index: "a(m)desague",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "h(m)desague",
		index: "h(m)desague",
		width: 1,
		sortable: false,
		align: "center"
	}];
	tableToGrid(d, {
		colNames: b,
		colModel: a,
		width: 500,
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 10,
		viewrecords: true,
		viewGrid: true,
		hidegrid: false
	})
}

function crearTablaMovimientoTierras(d) {
	var b = ["Movimiento de Tierras", "M3", "Movimiento de Tierras", "M3"];
	var a = [{
		name: "movimientoTierraAgua",
		index: "movimientoTierraAgua",
		width: 6,
		sortable: false,
		align: "center"
	}, {
		name: "m2agua",
		index: "m2agua",
		width: 1,
		sortable: false,
		align: "center"
	}, {
		name: "movimientoTierraDesague",
		index: "movimientoTierraDesague",
		width: 6,
		sortable: false,
		align: "center"
	}, {
		name: "m2desague",
		index: "m2desague",
		width: 1,
		sortable: false,
		align: "center"
	}];
	tableToGrid(d, {
		colNames: b,
		colModel: a,
		width: 500,
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 10,
		viewrecords: true,
		viewGrid: true,
		hidegrid: false
	})
}

function habilitarAguaTipoTerreno(d, c, b, a, e) {
	$(c).hide();
	$(b).hide();
	$(a).hide();
	$(e).val("");
	switch (d) {
		case TIPO_TERRENO.TERRENO_NORMAL:
			$(c).show();
			$(b).val("");
			$(a).val("");
			break;
		case TIPO_TERRENO.TERRENO_SEMIROCOSO:
			$(a).show();
			$(c).val("");
			$(b).val("");
			break;
		case TIPO_TERRENO.TERRENO_ROCOSO:
			$(b).show();
			$(c).val("");
			$(a).val("");
			break
	}
}

function habilitarDesagueTipoTerreno(e, b, a, c, d) {
	$(b).hide();
	$(a).hide();
	$(c).hide();
	$(d).val("");
	switch (e) {
		case TIPO_TERRENO.TERRENO_NORMAL:
			$(b).show();
			$(a).val("");
			$(c).val("");
			break;
		case TIPO_TERRENO.TERRENO_SEMIROCOSO:
			$(c).show();
			$(b).val("");
			$(a).val("");
			break;
		case TIPO_TERRENO.TERRENO_ROCOSO:
			$(a).show();
			$(b).val("");
			$(c).val("");
			break
	}
}

function lpad(c, a, b) {
	b = b || "0";
	c = c + "";
	return c.length >= a ? c : new Array(a - c.length + 1).join(b) + c
}

function crearTablaSuministrosAceptados(e, b) {
	var d = ["ID", "Suministro", "Cod. Catastral", "Cliente", "Direcci\xF3n", "<img src=\u0027imagenes/delete_icon.png\u0027/>"];
	var a = [{
		name: "id",
		index: "id",
		width: 2,
		sorttype: "int",
		align: "center",
		hidden: true
	}, {
		name: "numInscripcion",
		index: "numInscripcion",
		width: 2,
		sorttype: "int",
		align: "center"
	}, {
		name: "codigoCatastral",
		index: "codigoCatastral",
		width: 3
	}, {
		name: "nombreCliente",
		index: "nombreCliente",
		width: 10
	}, {
		name: "direccionPredio",
		index: "direccionPredio",
		width: 10
	}, {
		name: "btnEliminar",
		index: "btnEliminar",
		width: 2,
		align: "center"
	}];
	tableToGrid(e, {
		colNames: d,
		colModel: a,
		width: 750,
		caption: "SUMINISTROS CARGADOS A PARTIR DE ARCHIVO",
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 10,
		rowList: [5, 10],
		viewrecords: true,
		viewGrid: true,
		hidegrid: false,
		pager: b,
		rownumbers: true
	});
	$(e).navGrid(b, {
		search: true,
		edit: false,
		add: false,
		del: false,
		searchtext: "Buscar"
	});
	$.addFuncBuscar(e);
	$(e).trigger("reloadGrid");
	$.addBtnImprimir(e)
}

function crearTablaSuministrosInconsistentes(e, b) {
	var d = ["Num Suministro", "Inconsistencia"];
	var a = [{
		name: "numInscripcion",
		index: "numInscripcion",
		width: 2,
		sorttype: "int",
		align: "center"
	}, {
		name: "inconsistencia",
		index: "inconsistencia",
		width: 10,
		align: "left"
	}];
	tableToGrid(e, {
		colNames: d,
		colModel: a,
		width: 650,
		caption: "SUMINISTROS CON INCONSISTENCIAS",
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 10,
		rowList: [10, 15, 20],
		viewrecords: true,
		viewGrid: true,
		hidegrid: false,
		pager: b,
		rownumbers: true
	});
	$(e).navGrid(b, {
		search: true,
		edit: false,
		add: false,
		del: false,
		searchtext: "Buscar"
	});
	$.addFuncBuscar(e);
	$(e).trigger("reloadGrid");
	$.addBtnImprimir(e)
}

function crearTablaSuministrosConMalFormato(e, b) {
	var d = ["Fila", "Columna", "Contenido", "Debe ser"];
	var a = [{
		name: "fila",
		index: "fila",
		width: 1,
		key: true,
		align: "center"
	}, {
		name: "columna",
		index: "columna",
		width: 2,
		key: true,
		align: "center"
	}, {
		name: "contenido",
		index: "contenido",
		width: 5,
		align: "center"
	}, {
		name: "debeser",
		index: "debeser",
		width: 2,
		align: "center"
	}];
	tableToGrid(e, {
		colNames: d,
		colModel: a,
		width: 450,
		caption: "SUMINISTROS CON MAL FORMATO",
		height: "auto",
		datatype: "local",
		url: "clientArray",
		cellsubmit: "clientArray",
		rowNum: 10,
		rowList: [10, 15, 20],
		viewrecords: true,
		viewGrid: true,
		hidegrid: false,
		pager: b,
		rownumbers: true
	});
	$(e).navGrid(b, {
		search: true,
		edit: false,
		add: false,
		del: false,
		searchtext: "Buscar"
	});
	$.addFuncBuscar(e);
	$(e).trigger("reloadGrid");
	$.addBtnImprimir(e)
}

function campoRegExp(c, b) {
	var d = new RegExp(b, "i");
	var a = $.trim($(c).val());
	return d.test(a)
}

function verificarExpresionOnKeyUp(c, b) {
	var d = new RegExp(b, "i");
	var a = $.trim($(c).val());
	if (!d.test(a)) {
		$(c).val(a.substring(0, (a.length - 1)))
	} else {
		$(c).val(a.toUpperCase())
	}
}

function calcularTipoPagoRecaudadorElectronico(b, a, c) {
	switch (b) {
		case "00000018":
			asignarValorAC(a, c, "");
			break;
		case "00000020":
		case "00000021":
			asignarValorAC(a, c, 13);
			break;
		case "00000022":
			asignarValorAC(a, c, 17);
			break;
		case "00000024":
			asignarValorAC(a, c, 18);
			break;
		case "00000025":
			asignarValorAC(a, c, 19);
			break;
		case "00000026":
			asignarValorAC(a, c, 20);
			break;
		case "00000027":
			asignarValorAC(a, c, 21);
			break;
		default:
			asignarValorAC(a, c, "")
	}
	$(a).attr("disabled", b != "00000018")
}

function bajarPantallaParaDetalle(a) {
	var c = (jQuery(a).jqGrid("getGridParam", "reccount") == 0) ? 1 : jQuery(a).jqGrid("getGridParam", "reccount");
	var b = c * 60;
	$("html,body").animate({
		scrollTop: b + "px"
	}, 100)
};