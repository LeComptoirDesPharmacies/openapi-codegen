package invalidPackageName

import controllers.Assets.Asset
import javax.inject.Inject
import play.api.{Configuration, Play}
import play.api.http.DefaultHttpErrorHandler

/**
  * Permet de configurer les routes d'accès aux fichiers statiques
  */
class Assets @Inject() (configuration: Configuration) extends controllers.AssetsBuilder(DefaultHttpErrorHandler) {
  val ASSETS_PATH = configuration.getString("assets.petstore.root.path")

  def public (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def img (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def js (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def css (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
  def doc (path: String, file: Asset) = {
    versioned(ASSETS_PATH.get+path, file)
  }
}