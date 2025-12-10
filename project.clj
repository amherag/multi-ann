(defproject multi-ann "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "http://example.com/FIXME"
  :license {:name "Eclipse Public License"
            :url "http://www.eclipse.org/legal/epl-v10.html"}
  :dependencies [[org.clojure/clojure "1.8.0"]
                 [com.github.yannrichet/JMathPlot "1.0.1"]
                 [net.mikera/core.matrix "0.51.0"]
                 [ronaldsuwandi/neuralnetworks "0.2.1"]
                 [clojure-csv "2.0.1"]]
  :main ^:skip-aot multi-ann.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all}})
