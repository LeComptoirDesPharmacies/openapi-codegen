package invalidPackageName

import controllers.Assets.Asset
import controllers.AssetsMetadata
import javax.inject.Inject
import play.api.http.DefaultHttpErrorHandler

/**
  * Permet de configurer les routes d'accès aux fichiers statiques
  */
class Assets @Inject() (assetsMetadata: AssetsMetadata) extends controllers.AssetsBuilder(DefaultHttpErrorHandler, assetsMetadata) {
  val ASSETS_PATH: String = "/public/lib/petstore"

  def public (path: String, file: Asset) = {
    versioned(ASSETS_PATH+path, file)
  }
  def img (path: String, file: Asset) = {
    versioned(ASSETS_PATH+path, file)
  }
  def js (path: String, file: Asset) = {
    versioned(ASSETS_PATH+path, file)
  }
  def css (path: String, file: Asset) = {
    versioned(ASSETS_PATH+path, file)
  }
  def doc (path: String, file: Asset) = {
    versioned(ASSETS_PATH+path, file)
  }
}