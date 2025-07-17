if (typeof dwr == 'undefined' || dwr.engine == undefined) throw new Error('You must include DWR engine before including this file');

(function() {
  if (dwr.engine._getObject("metodosJava") == undefined) {
    var p;
    
    p = {};
    p._path = '/sisgeco/dwr';

    /**
     * @param {long} p0 a param
     * @param {function|Object} callback callback function or options object
     */
    p.obtenerListaLocalidadesDeZonal = function(p0, callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'obtenerListaLocalidadesDeZonal', arguments);
    };

    /**
     * @param {class java.lang.String} p0 a param
     * @param {function|Object} callback callback function or options object
     */
    p.validarRUC = function(p0, callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'validarRUC', arguments);
    };

    /**
     * @param {function|Object} callback callback function or options object
     */
    p.getVersionSisgeco = function(callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'getVersionSisgeco', arguments);
    };

    /**
     * @param {class java.lang.Long} p0 a param
     * @param {class java.lang.Long} p1 a param
     * @param {class java.lang.String} p2 a param
     * @param {class java.lang.Integer} p3 a param
     * @param {class java.lang.Integer} p4 a param
     * @param {class java.lang.String} p5 a param
     * @param {function|Object} callback callback function or options object
     */
    p.generarMuestraAleatoriaCloroResidualRedesDeDistribucion = function(p0, p1, p2, p3, p4, p5, callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'generarMuestraAleatoriaCloroResidualRedesDeDistribucion', arguments);
    };

    /**
     * @param {class java.lang.Integer} p0 a param
     * @param {class java.lang.Integer} p1 a param
     * @param {class java.lang.Integer} p2 a param
     * @param {class java.lang.Integer} p3 a param
     * @param {class java.lang.Integer} p4 a param
     * @param {function|Object} callback callback function or options object
     */
    p.obtenerListadoPuntosPorDistrito = function(p0, p1, p2, p3, p4, callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'obtenerListadoPuntosPorDistrito', arguments);
    };

    /**
     * @param {function|Object} callback callback function or options object
     */
    p.obtenerParametrosPruebas = function(callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'obtenerParametrosPruebas', arguments);
    };

    /**
     * @param {int} p0 a param
     * @param {function|Object} callback callback function or options object
     */
    p.obtenerfechaAPartirDeNumeroDeDias = function(p0, callback) {
      return dwr.engine._execute(p._path, 'metodosJava', 'obtenerfechaAPartirDeNumeroDeDias', arguments);
    };
    
    dwr.engine._setObject("metodosJava", p);
  }
})();
